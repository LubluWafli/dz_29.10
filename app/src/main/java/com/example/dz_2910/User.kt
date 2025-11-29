package com.example.dz_2910.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class Question(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val question: String,

    val answer1: String,
    val answer2: String,
    val answer3: String,
    val answer4: String,

    val rightAnswer: Int // 1, 2, 3 или 4
)