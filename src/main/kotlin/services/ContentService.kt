package com.example.services

import com.example.database.DatabaseConfig
import com.example.models.*
import java.time.LocalDate

class ContentService {
    
    fun getDailyContent(date: LocalDate = LocalDate.now()): DailyContent? {
        return DatabaseConfig.getDailyContent(date)
    }

    fun getDailyContentRange(start: LocalDate, end: LocalDate): List<DailyContent> {
        return DatabaseConfig.getDailyContentRange(start, end)
    }
    
    fun addWeeklyContent(weeklyContent: WeeklyContent, startDate: LocalDate) {
        DatabaseConfig.addWeeklyContent(weeklyContent, startDate)
    }
    
    fun addMovie(movie: Movie) {
        DatabaseConfig.addMovie(movie)
    }
    
    fun addBook(book: Book) {
        DatabaseConfig.addBook(book)
    }
    
    fun addQuote(quote: Quote) {
        DatabaseConfig.addQuote(quote)
    }
    
    fun addWord(word: Word) {
        DatabaseConfig.addWord(word)
    }

    fun setMovieForDate(movie: Movie) = DatabaseConfig.setMovieForDate(movie)
    fun setBookForDate(book: Book) = DatabaseConfig.setBookForDate(book)
    fun setQuoteForDate(quote: Quote) = DatabaseConfig.setQuoteForDate(quote)
    fun setWordForDate(word: Word) = DatabaseConfig.setWordForDate(word)
    fun setDailyContent(dailyContent: DailyContent) = DatabaseConfig.setDailyContent(dailyContent)
}
