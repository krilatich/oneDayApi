package com.example.database

import com.example.models.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.time.LocalDate

object DatabaseConfig {
    fun init() {
        Database.connect(
            url = "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1;",
            driver = "org.h2.Driver"
        )
        
        transaction {
            SchemaUtils.create(Movies, Books, Quotes, Words)
        }
    }
    
    fun getDailyContent(date: LocalDate): DailyContent? {
        return transaction {
            val movie = Movies.selectAll().where { Movies.date eq date }
                .map { 
                    Movie(
                        id = it[Movies.id].value,
                        title = it[Movies.title],
                        description = it[Movies.description],
                        rating = it[Movies.rating],
                        year = it[Movies.year],
                        imageUrl = it[Movies.imageUrl],
                        date = it[Movies.date].toString()
                    )
                }.firstOrNull()
                
            val book = Books.selectAll().where { Books.date eq date }
                .map {
                    Book(
                        id = it[Books.id].value,
                        title = it[Books.title],
                        author = it[Books.author],
                        description = it[Books.description],
                        date = it[Books.date].toString()
                    )
                }.firstOrNull()
                
            val quote = Quotes.selectAll().where { Quotes.date eq date }
                .map {
                    Quote(
                        id = it[Quotes.id].value,
                        text = it[Quotes.text],
                        author = it[Quotes.author],
                        date = it[Quotes.date].toString()
                    )
                }.firstOrNull()
                
            val word = Words.selectAll().where { Words.date eq date }
                .map {
                    Word(
                        id = it[Words.id].value,
                        english = it[Words.english],
                        translation = it[Words.translation],
                        transcription = it[Words.transcription],
                        date = it[Words.date].toString()
                    )
                }.firstOrNull()
            
            if (movie != null && book != null && quote != null && word != null) {
                DailyContent(movie, book, quote, word, date.toString())
            } else {
                null
            }
        }
    }
    
    fun addMovie(movie: Movie) {
        transaction {
            Movies.insert {
                it[title] = movie.title
                it[description] = movie.description
                it[rating] = movie.rating
                it[year] = movie.year
                it[imageUrl] = movie.imageUrl
                it[date] = LocalDate.parse(movie.date)
            }
        }
    }
    
    fun addBook(book: Book) {
        transaction {
            Books.insert {
                it[title] = book.title
                it[author] = book.author
                it[description] = book.description
                it[date] = LocalDate.parse(book.date)
            }
        }
    }
    
    fun addQuote(quote: Quote) {
        transaction {
            Quotes.insert {
                it[text] = quote.text
                it[author] = quote.author
                it[date] = LocalDate.parse(quote.date)
            }
        }
    }
    
    fun addWord(word: Word) {
        transaction {
            Words.insert {
                it[english] = word.english
                it[translation] = word.translation
                it[transcription] = word.transcription
                it[date] = LocalDate.parse(word.date)
            }
        }
    }
    
    fun addWeeklyContent(weeklyContent: WeeklyContent, startDate: LocalDate) {
        transaction {
            weeklyContent.movies.forEachIndexed { index, movie ->
                Movies.insert {
                    it[title] = movie.title
                    it[description] = movie.description
                    it[rating] = movie.rating
                    it[year] = movie.year
                    it[imageUrl] = movie.imageUrl
                    it[date] = startDate.plusDays(index.toLong())
                }
            }
            
            weeklyContent.books.forEachIndexed { index, book ->
                Books.insert {
                    it[title] = book.title
                    it[author] = book.author
                    it[description] = book.description
                    it[date] = startDate.plusDays(index.toLong())
                }
            }
            
            weeklyContent.quotes.forEachIndexed { index, quote ->
                Quotes.insert {
                    it[text] = quote.text
                    it[author] = quote.author
                    it[date] = startDate.plusDays(index.toLong())
                }
            }
            
            weeklyContent.words.forEachIndexed { index, word ->
                Words.insert {
                    it[english] = word.english
                    it[translation] = word.translation
                    it[transcription] = word.transcription
                    it[date] = startDate.plusDays(index.toLong())
                }
            }
        }
    }

    fun setMovieForDate(movie: Movie) {
        val targetDate = LocalDate.parse(movie.date)
        transaction {
            Movies.deleteWhere { Movies.date eq targetDate }
            Movies.insert {
                it[title] = movie.title
                it[description] = movie.description
                it[rating] = movie.rating
                it[year] = movie.year
                it[imageUrl] = movie.imageUrl
                it[date] = targetDate
            }
        }
    }

    fun setBookForDate(book: Book) {
        val targetDate = LocalDate.parse(book.date)
        transaction {
            Books.deleteWhere { Books.date eq targetDate }
            Books.insert {
                it[title] = book.title
                it[author] = book.author
                it[description] = book.description
                it[date] = targetDate
            }
        }
    }

    fun setQuoteForDate(quote: Quote) {
        val targetDate = LocalDate.parse(quote.date)
        transaction {
            Quotes.deleteWhere { Quotes.date eq targetDate }
            Quotes.insert {
                it[text] = quote.text
                it[author] = quote.author
                it[date] = targetDate
            }
        }
    }

    fun setWordForDate(word: Word) {
        val targetDate = LocalDate.parse(word.date)
        transaction {
            Words.deleteWhere { Words.date eq targetDate }
            Words.insert {
                it[english] = word.english
                it[translation] = word.translation
                it[transcription] = word.transcription
                it[date] = targetDate
            }
        }
    }

    fun setDailyContent(dailyContent: DailyContent) {
        val d = LocalDate.parse(dailyContent.date)
        // Принудительно выравниваем даты вложенных сущностей
        setMovieForDate(dailyContent.movie.copy(date = d.toString()))
        setBookForDate(dailyContent.book.copy(date = d.toString()))
        setQuoteForDate(dailyContent.quote.copy(date = d.toString()))
        setWordForDate(dailyContent.word.copy(date = d.toString()))
    }

    fun getDailyContentRange(start: LocalDate, end: LocalDate): List<DailyContent> {
        return transaction {
            val moviesByDate = Movies
                .selectAll()
                .where { Movies.date.between(start, end) }
                .associateBy({ it[Movies.date] }) {
                    Movie(
                        id = it[Movies.id].value,
                        title = it[Movies.title],
                        description = it[Movies.description],
                        rating = it[Movies.rating],
                        year = it[Movies.year],
                        imageUrl = it[Movies.imageUrl],
                        date = it[Movies.date].toString()
                    )
                }

            val booksByDate = Books
                .selectAll()
                .where { Books.date.between(start, end) }
                .associateBy({ it[Books.date] }) {
                    Book(
                        id = it[Books.id].value,
                        title = it[Books.title],
                        author = it[Books.author],
                        description = it[Books.description],
                        date = it[Books.date].toString()
                    )
                }

            val quotesByDate = Quotes
                .selectAll()
                .where { Quotes.date.between(start, end) }
                .associateBy({ it[Quotes.date] }) {
                    Quote(
                        id = it[Quotes.id].value,
                        text = it[Quotes.text],
                        author = it[Quotes.author],
                        date = it[Quotes.date].toString()
                    )
                }

            val wordsByDate = Words
                .selectAll()
                .where { Words.date.between(start, end) }
                .associateBy({ it[Words.date] }) {
                    Word(
                        id = it[Words.id].value,
                        english = it[Words.english],
                        translation = it[Words.translation],
                        transcription = it[Words.transcription],
                        date = it[Words.date].toString()
                    )
                }

            val results = mutableListOf<DailyContent>()
            var current = start
            while (!current.isAfter(end)) {
                val movie = moviesByDate[current]
                val book = booksByDate[current]
                val quote = quotesByDate[current]
                val word = wordsByDate[current]
                if (movie != null && book != null && quote != null && word != null) {
                    results.add(
                        DailyContent(
                            movie = movie,
                            book = book,
                            quote = quote,
                            word = word,
                            date = current.toString()
                        )
                    )
                }
                current = current.plusDays(1)
            }
            results
        }
    }
}
