package com.example.quizapplottie.model

data class Question(
    val id: Long,
    val text: String,
    val a: String,
    val b: String,
    val c: String,
    val d: String,
    val correctIndex: Int
)
