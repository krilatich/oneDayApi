package com.example

import com.example.models.*
import com.example.services.ContentService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.time.LocalDate
import java.time.format.DateTimeParseException

fun Application.configureRouting() {
    val contentService = ContentService()
    
    routing {
        get("/") {
            call.respondText("Daily Content API")
        }
        
        // User endpoints
        get("/api/daily") {
            try {
                val dateParam = call.request.queryParameters["date"]
                val date = if (dateParam != null) {
                    try {
                        LocalDate.parse(dateParam)
                    } catch (e: DateTimeParseException) {
                        call.respond(HttpStatusCode.BadRequest, "Invalid date format. Use YYYY-MM-DD")
                        return@get
                    }
                } else {
                    LocalDate.now()
                }
                
                val dailyContent = contentService.getDailyContent(date)
                if (dailyContent != null) {
                    call.respond(dailyContent)
                } else {
                    call.respond(HttpStatusCode.NotFound, "No content found for date: $date")
                }
            } catch (e: Exception) {
                call.respond(HttpStatusCode.InternalServerError, "Internal server error: ${e.message}")
            }
        }

        get("/api/daily/range") {
            val startParam = call.request.queryParameters["start"]
            val endParam = call.request.queryParameters["end"]
            if (startParam == null || endParam == null) {
                call.respond(HttpStatusCode.BadRequest, "Query params 'start' and 'end' are required and must be YYYY-MM-DD")
                return@get
            }
            val start = try { LocalDate.parse(startParam) } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Invalid 'start' date format. Use YYYY-MM-DD")
                return@get
            }
            val end = try { LocalDate.parse(endParam) } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Invalid 'end' date format. Use YYYY-MM-DD")
                return@get
            }
            if (end.isBefore(start)) {
                call.respond(HttpStatusCode.BadRequest, "'end' must be on or after 'start'")
                return@get
            }
            val items = contentService.getDailyContentRange(start, end)
            call.respond(items)
        }
        
        // Admin endpoints
        put("/api/admin/daily") {
            try {
                val daily = call.receive<DailyContent>()
                contentService.setDailyContent(daily)
                call.respond(HttpStatusCode.OK, "Daily content set for ${daily.date}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error setting daily content: ${e.message}")
            }
        }

        put("/api/admin/movie") {
            try {
                val movie = call.receive<Movie>()
                contentService.setMovieForDate(movie)
                call.respond(HttpStatusCode.OK, "Movie set for ${movie.date}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error setting movie: ${e.message}")
            }
        }

        put("/api/admin/book") {
            try {
                val book = call.receive<Book>()
                contentService.setBookForDate(book)
                call.respond(HttpStatusCode.OK, "Book set for ${book.date}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error setting book: ${e.message}")
            }
        }

        put("/api/admin/quote") {
            try {
                val quote = call.receive<Quote>()
                contentService.setQuoteForDate(quote)
                call.respond(HttpStatusCode.OK, "Quote set for ${quote.date}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error setting quote: ${e.message}")
            }
        }

        put("/api/admin/word") {
            try {
                val word = call.receive<Word>()
                contentService.setWordForDate(word)
                call.respond(HttpStatusCode.OK, "Word set for ${word.date}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error setting word: ${e.message}")
            }
        }
        post("/api/admin/weekly") {
            try {
                val request = call.receive<WeeklyContentRequest>()
                val startDate = LocalDate.parse(request.startDate)
                
                contentService.addWeeklyContent(request.content, startDate)
                call.respond(HttpStatusCode.Created, "Weekly content added successfully")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error adding weekly content: ${e.message}")
            }
        }
        
        post("/api/admin/movie") {
            try {
                val movie = call.receive<Movie>()
                contentService.addMovie(movie)
                call.respond(HttpStatusCode.Created, "Movie added successfully")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error adding movie: ${e.message}")
            }
        }
        
        post("/api/admin/book") {
            try {
                val book = call.receive<Book>()
                contentService.addBook(book)
                call.respond(HttpStatusCode.Created, "Book added successfully")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error adding book: ${e.message}")
            }
        }
        
        post("/api/admin/quote") {
            try {
                val quote = call.receive<Quote>()
                contentService.addQuote(quote)
                call.respond(HttpStatusCode.Created, "Quote added successfully")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error adding quote: ${e.message}")
            }
        }
        
        post("/api/admin/word") {
            try {
                val word = call.receive<Word>()
                contentService.addWord(word)
                call.respond(HttpStatusCode.Created, "Word added successfully")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error adding word: ${e.message}")
            }
        }
    }
}
