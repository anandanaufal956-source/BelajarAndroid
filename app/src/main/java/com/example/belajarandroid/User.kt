package com.example.belajarandroid

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [Index(value = ["username"], unique = true)]
)
class User (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val firstname: String,
    val lastname: String,
    val password: String
)