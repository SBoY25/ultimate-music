package com.sboyx.ultimate_music.data.local

import com.sboyx.ultimate_music.data.model.Song
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SampleDataGenerator @Inject constructor(
    private val songDao: SongDao
) {
    
    suspend fun generateSampleData() = withContext(Dispatchers.IO) {
        val sampleSongs = listOf(
            Song(
                id = "1",
                title = "Bohemian Rhapsody",
                artist = "Queen",
                album = "A Night at the Opera",
                duration = 355000L, // 5:55
                filePath = "/storage/emulated/0/Music/bohemian_rhapsody.mp3",
                genre = "Rock",
                year = 1975,
                rating = 4.8f,
                playCount = 150,
                isLocal = true
            ),
            Song(
                id = "2",
                title = "Hotel California",
                artist = "Eagles",
                album = "Hotel California",
                duration = 391000L, // 6:31
                filePath = "/storage/emulated/0/Music/hotel_california.mp3",
                genre = "Rock",
                year = 1976,
                rating = 4.7f,
                playCount = 120,
                isLocal = true
            ),
            Song(
                id = "3",
                title = "Imagine",
                artist = "John Lennon",
                album = "Imagine",
                duration = 183000L, // 3:03
                filePath = "/storage/emulated/0/Music/imagine.mp3",
                genre = "Pop",
                year = 1971,
                rating = 4.9f,
                playCount = 200,
                isLocal = true
            ),
            Song(
                id = "4",
                title = "Stairway to Heaven",
                artist = "Led Zeppelin",
                album = "Led Zeppelin IV",
                duration = 482000L, // 8:02
                filePath = "/storage/emulated/0/Music/stairway_to_heaven.mp3",
                genre = "Rock",
                year = 1971,
                rating = 4.8f,
                playCount = 180,
                isLocal = true
            ),
            Song(
                id = "5",
                title = "Sweet Child O' Mine",
                artist = "Guns N' Roses",
                album = "Appetite for Destruction",
                duration = 356000L, // 5:56
                filePath = "/storage/emulated/0/Music/sweet_child_o_mine.mp3",
                genre = "Rock",
                year = 1987,
                rating = 4.6f,
                playCount = 160,
                isLocal = true
            ),
            Song(
                id = "6",
                title = "Billie Jean",
                artist = "Michael Jackson",
                album = "Thriller",
                duration = 294000L, // 4:54
                filePath = "/storage/emulated/0/Music/billie_jean.mp3",
                genre = "Pop",
                year = 1982,
                rating = 4.7f,
                playCount = 220,
                isLocal = true
            ),
            Song(
                id = "7",
                title = "Smells Like Teen Spirit",
                artist = "Nirvana",
                album = "Nevermind",
                duration = 301000L, // 5:01
                filePath = "/storage/emulated/0/Music/smells_like_teen_spirit.mp3",
                genre = "Grunge",
                year = 1991,
                rating = 4.5f,
                playCount = 190,
                isLocal = true
            ),
            Song(
                id = "8",
                title = "Wonderwall",
                artist = "Oasis",
                album = "What's the Story Morning Glory?",
                duration = 258000L, // 4:18
                filePath = "/storage/emulated/0/Music/wonderwall.mp3",
                genre = "Britpop",
                year = 1995,
                rating = 4.4f,
                playCount = 170,
                isLocal = true
            ),
            Song(
                id = "9",
                title = "Yesterday",
                artist = "The Beatles",
                album = "Help!",
                duration = 125000L, // 2:05
                filePath = "/storage/emulated/0/Music/yesterday.mp3",
                genre = "Pop",
                year = 1965,
                rating = 4.9f,
                playCount = 250,
                isLocal = true
            ),
            Song(
                id = "10",
                title = "Purple Rain",
                artist = "Prince",
                album = "Purple Rain",
                duration = 518000L, // 8:38
                filePath = "/storage/emulated/0/Music/purple_rain.mp3",
                genre = "Pop Rock",
                year = 1984,
                rating = 4.8f,
                playCount = 140,
                isLocal = true
            )
        )
        
        songDao.insertSongs(sampleSongs)
    }
}
