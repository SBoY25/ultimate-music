package com.sboyx.ultimate_music.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchResponse(
    @Json(name = "results")
    val results: List<SearchResult>
)

@JsonClass(generateAdapter = true)
data class SearchResult(
    @Json(name = "id")
    val id: String,
    @Json(name = "title")
    val title: String,
    @Json(name = "artist")
    val artist: String,
    @Json(name = "album")
    val album: String? = null,
    @Json(name = "duration")
    val duration: Long,
    @Json(name = "url")
    val url: String,
    @Json(name = "thumbnail")
    val thumbnailUrl: String? = null,
    @Json(name = "genre")
    val genre: String? = null,
    @Json(name = "year")
    val year: Int? = null
)
