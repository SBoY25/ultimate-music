package com.sboyx.ultimate_music.data.local

import androidx.room.*
import com.sboyx.ultimate_music.data.model.RecentTrack
import kotlinx.coroutines.flow.Flow

@Dao
interface RecentTrackDao {
    @Query("SELECT * FROM recent_tracks ORDER BY playedAt DESC")
    fun getAllRecentTracks(): Flow<List<RecentTrack>>

    @Query("SELECT * FROM recent_tracks ORDER BY playedAt DESC LIMIT :limit")
    fun getRecentTracks(limit: Int = 50): Flow<List<RecentTrack>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecentTrack(recentTrack: RecentTrack)

    @Delete
    suspend fun deleteRecentTrack(recentTrack: RecentTrack)

    @Query("DELETE FROM recent_tracks WHERE playedAt < :cutoffTime")
    suspend fun deleteOldTracks(cutoffTime: Long)

    @Query("DELETE FROM recent_tracks")
    suspend fun clearAllRecentTracks()
}
