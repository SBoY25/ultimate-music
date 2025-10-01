package com.sboyx.ultimate_music.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "songs")
@JsonClass(generateAdapter = true)
data class Song(
    @PrimaryKey
    val id: String,
    val title: String,
    val artist: String,
    val album: String? = null,
    val duration: Long, // in milliseconds
    val filePath: String? = null, // for local songs
    val url: String? = null, // for online songs
    val thumbnailUrl: String? = null,
    val genre: String? = null,
    val year: Int? = null,
    val rating: Float = 0f, // 0-5 stars
    val playCount: Int = 0,
    val isLocal: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
