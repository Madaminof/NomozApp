package com.example.nomozapp.data.db.hadisDb

data class Hadith(
    val id: Int,
    val text: String,
    val narrator: String?,
    val source: String?
)
