package com.vanshika.quotecomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.vanshika.quotecomposeapp.data.QuoteRepository
import com.vanshika.quotecomposeapp.ui.theme.QuoteComposeAppTheme
import com.vanshika.quotecomposeapp.ui.theme.QuoteScreen
import com.vanshika.quotecomposeapp.ui.theme.QuoteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuoteComposeAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuoteScreen(viewModel = QuoteViewModel(QuoteRepository()))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuoteComposeAppTheme {
        QuoteScreen(viewModel = QuoteViewModel(QuoteRepository()))
    }
}