package com.sboyx.ultimate_music.data.local

import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.room.migration.Migration
import com.sboyx.ultimate_music.data.model.Song
import com.sboyx.ultimate_music.data.model.RecentTrack
import com.sboyx.ultimate_music.data.model.Playlist

@Database(
    entities = [Song::class, RecentTrack::class, Playlist::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class MusicDatabase : RoomDatabase() {
    abstract fun songDao(): SongDao
    abstract fun recentTrackDao(): RecentTrackDao
    abstract fun playlistDao(): PlaylistDao

    companion object {
        const val DATABASE_NAME = "music_database"
    }
}

class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return value.joinToString(",")
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        return if (value.isEmpty()) emptyList() else value.split(",")
    }
}
