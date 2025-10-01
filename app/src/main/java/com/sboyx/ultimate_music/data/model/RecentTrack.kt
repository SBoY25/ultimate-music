package com.sboyx.ultimate_music.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "recent_tracks")
@JsonClass(generateAdapter = true)
data class RecentTrack(
    @PrimaryKey
    val id: String,
    val songId: String,
    val playedAt: Long = System.currentTimeMillis(),
    val playDuration: Long = 0L // how long the song was played
)
