package com.example.models

import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class Movie(
    val id: Int = 0,
    val title: String,
    val description: String,
    val rating: Double,
    val year: Int,
    val imageUrl: String,
    val date: String
)

@Serializable
data class Book(
    val id: Int = 0,
    val title: String,
    val author: String,
    val description: String,
    val date: String
)

@Serializable
data class Quote(
    val id: Int = 0,
    val text: String,
    val author: String,
    val date: String
)

@Serializable
data class Word(
    val id: Int = 0,
    val english: String,
    val translation: String,
    val transcription: String,
    val date: String
)

@Serializable
data class DailyContent(
    val movie: Movie,
    val book: Book,
    val quote: Quote,
    val word: Word,
    val date: String
)

@Serializable
data class WeeklyContent(
    val movies: List<Movie>,
    val books: List<Book>,
    val quotes: List<Quote>,
    val words: List<Word>
)

@Serializable
data class WeeklyContentRequest(
    val content: WeeklyContent,
    val startDate: String
)
