package com.abgamerz.innertune.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "songs")
data class Song(
    @PrimaryKey
    val id: String,
    val title: String,
    val artist: String,
    val albumName: String,
    val imageUrl: String,
    val streamUrl: String,
    val duration: Long
)
