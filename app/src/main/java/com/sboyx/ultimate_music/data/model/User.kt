package com.sboyx.ultimate_music.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "users")
@JsonClass(generateAdapter = true)
data class User(
    @PrimaryKey
    val uid: String,
    val email: String,
    val displayName: String? = null,
    val photoUrl: String? = null,
    val language: String = "en", // "en" or "my"
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long = System.currentTimeMillis()
)
