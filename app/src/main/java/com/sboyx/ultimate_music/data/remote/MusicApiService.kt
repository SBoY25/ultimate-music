package com.sboyx.ultimate_music.data.remote

import com.sboyx.ultimate_music.data.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MusicApiService {
    @GET("search")
    suspend fun searchMusic(
        @Query("q") query: String,
        @Query("limit") limit: Int = 20,
        @Query("type") type: String = "track"
    ): SearchResponse

    @GET("trending")
    suspend fun getTrendingMusic(
        @Query("limit") limit: Int = 20
    ): SearchResponse

    @GET("recommendations")
    suspend fun getRecommendations(
        @Query("genre") genre: String? = null,
        @Query("limit") limit: Int = 20
    ): SearchResponse
}
