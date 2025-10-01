package com.sboyx.ultimate_music.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class AppSettings(
    val language: String = "en", // "en" or "my"
    val theme: String = "system", // "light", "dark", "system"
    val autoPlay: Boolean = true,
    val shuffleMode: Boolean = false,
    val repeatMode: String = "none" // "none", "one", "all"
)
