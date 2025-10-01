package com.sboyx.ultimate_music.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sboyx.ultimate_music.data.local.SampleDataGenerator
import com.sboyx.ultimate_music.data.local.SongDao
import com.sboyx.ultimate_music.data.model.Song
import com.sboyx.ultimate_music.data.remote.MusicApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val songDao: SongDao,
    private val musicApiService: MusicApiService,
    private val sampleDataGenerator: SampleDataGenerator
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadLocalSongs()
        generateInitialData()
    }
    
    private fun generateInitialData() {
        viewModelScope.launch {
            // Generate sample data if database is empty
            val songCount = songDao.getAllSongs().collect { songs ->
                if (songs.isEmpty()) {
                    sampleDataGenerator.generateSampleData()
                }
            }
        }
    }
    
    private fun loadLocalSongs() {
        viewModelScope.launch {
            songDao.getLocalSongs().collect { songs ->
                _uiState.value = _uiState.value.copy(localSongs = songs)
            }
        }
    }
    
    fun showSearchDialog() {
        _uiState.value = _uiState.value.copy(showSearchDialog = true)
    }
    
    fun hideSearchDialog() {
        _uiState.value = _uiState.value.copy(showSearchDialog = false)
    }
    
    fun searchOnlineMusic(query: String) {
        if (query.isBlank()) return
        
        _uiState.value = _uiState.value.copy(isSearching = true)
        
        viewModelScope.launch {
            try {
                val response = musicApiService.searchMusic(query)
                val songs = response.results.map { result ->
                    Song(
                        id = result.id,
                        title = result.title,
                        artist = result.artist,
                        album = result.album,
                        duration = result.duration,
                        url = result.url,
                        thumbnailUrl = result.thumbnailUrl,
                        genre = result.genre,
                        year = result.year,
                        isLocal = false
                    )
                }
                
                // Save online songs to database
                songDao.insertSongs(songs)
                
                _uiState.value = _uiState.value.copy(
                    isSearching = false,
                    showSearchDialog = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSearching = false,
                    errorMessage = e.message ?: "Search failed"
                )
            }
        }
    }
    
    fun playSong(song: Song) {
        viewModelScope.launch {
            // Increment play count
            songDao.incrementPlayCount(song.id)
            
            // Add to recent tracks
            // This would typically be handled by a music player service
            // For now, we'll just update the play count
        }
    }
    
    fun updateSongRating(songId: String, rating: Float) {
        viewModelScope.launch {
            songDao.updateRating(songId, rating)
        }
    }
    
    data class HomeUiState(
        val localSongs: List<Song> = emptyList(),
        val isLoading: Boolean = false,
        val isSearching: Boolean = false,
        val showSearchDialog: Boolean = false,
        val errorMessage: String? = null
    )
}
