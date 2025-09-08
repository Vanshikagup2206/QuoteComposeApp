package com.vanshika.quotecomposeapp.data

import javax.inject.Inject

class QuoteRepository @Inject constructor(){
    private val quotes = listOf(
        "Believe in yourself",
        "Stay hungry, stay foolish",
        "Code is like humor. when you have to explain it, it's bad"
    )

    fun getRandomQuote() : String{
        return quotes.random()
    }
}