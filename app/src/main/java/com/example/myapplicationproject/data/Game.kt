package com.example.myapplicationproject.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val platform: String,
    val rating: Int, // 1 to 5 stars
    val isCompleted: Boolean,
    val genre: String = "",
    val notes: String = ""
)
