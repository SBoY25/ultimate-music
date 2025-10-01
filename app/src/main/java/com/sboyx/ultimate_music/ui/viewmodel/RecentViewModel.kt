package com.sboyx.ultimate_music.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sboyx.ultimate_music.data.local.RecentTrackDao
import com.sboyx.ultimate_music.data.local.SongDao
import com.sboyx.ultimate_music.data.model.RecentTrack
import com.sboyx.ultimate_music.data.model.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecentViewModel @Inject constructor(
    private val recentTrackDao: RecentTrackDao,
    private val songDao: SongDao
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(RecentUiState())
    val uiState: StateFlow<RecentUiState> = _uiState.asStateFlow()
    
    init {
        loadRecentSongs()
    }
    
    private fun loadRecentSongs() {
        viewModelScope.launch {
            combine(
                recentTrackDao.getRecentTracks(50),
                songDao.getAllSongs()
            ) { recentTracks, allSongs ->
                val songMap = allSongs.associateBy { it.id }
                recentTracks.mapNotNull { recentTrack ->
                    songMap[recentTrack.songId]
                }
            }.collect { songs ->
                _uiState.value = _uiState.value.copy(recentSongs = songs)
            }
        }
    }
    
    fun playSong(song: Song) {
        viewModelScope.launch {
            // Add to recent tracks
            val recentTrack = RecentTrack(
                id = "${song.id}_${System.currentTimeMillis()}",
                songId = song.id,
                playedAt = System.currentTimeMillis()
            )
            recentTrackDao.insertRecentTrack(recentTrack)
            
            // Increment play count
            songDao.incrementPlayCount(song.id)
        }
    }
    
    fun updateSongRating(songId: String, rating: Float) {
        viewModelScope.launch {
            songDao.updateRating(songId, rating)
        }
    }
    
    fun clearRecentTracks() {
        viewModelScope.launch {
            recentTrackDao.clearAllRecentTracks()
        }
    }
    
    data class RecentUiState(
        val recentSongs: List<Song> = emptyList(),
        val isLoading: Boolean = false,
        val errorMessage: String? = null
    )
}
