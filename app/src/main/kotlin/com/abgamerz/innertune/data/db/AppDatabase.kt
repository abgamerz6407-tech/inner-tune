package com.abgamerz.innertune.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.abgamerz.innertune.data.model.Song

@Database(entities = [Song::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun songDao(): SongDao
}
