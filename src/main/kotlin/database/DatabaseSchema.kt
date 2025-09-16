package com.example.database

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.javatime.date

object Movies : IntIdTable() {
    val title = varchar("title", 255)
    val description = text("description")
    val rating = double("rating")
    val year = integer("year")
    val imageUrl = varchar("image_url", 500)
    val date = date("date").uniqueIndex()
}

object Books : IntIdTable() {
    val title = varchar("title", 255)
    val author = varchar("author", 255)
    val description = text("description")
    val date = date("date").uniqueIndex()
}

object Quotes : IntIdTable() {
    val text = text("text")
    val author = varchar("author", 255)
    val date = date("date").uniqueIndex()
}

object Words : IntIdTable() {
    val english = varchar("english", 255)
    val translation = varchar("translation", 255)
    val transcription = varchar("transcription", 255)
    val date = date("date").uniqueIndex()
}
