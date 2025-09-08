package com.vanshika.quotecomposeapp.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.vanshika.quotecomposeapp.data.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(private val repo: QuoteRepository) : ViewModel() {
    var quote by mutableStateOf("Click the button to get a quote")

    fun getQuote(){
        quote = repo.getRandomQuote()
    }
}