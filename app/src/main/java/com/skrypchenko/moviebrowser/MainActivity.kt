
package com.skrypchenko.moviebrowser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.skrypchenko.moviebrowser.di.AppContainer
import com.skrypchenko.moviebrowser.ui.screen.MainScreen
import com.skrypchenko.moviebrowser.ui.theme.MovieBrowserTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieBrowserTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MovieBrowserApp(this)
                }
            }
        }
    }
}

@Composable
fun MovieBrowserApp(context: android.content.Context) {
    val appContainer = remember { AppContainer(context) }
    MainScreen(appContainer)
}