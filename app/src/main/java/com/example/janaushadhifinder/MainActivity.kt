package com.example.janaushadhifinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.janaushadhifinder.ui.screens.JanAushadhiApp
import com.example.janaushadhifinder.ui.theme.JanAushadhiFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JanAushadhiFinderTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    JanAushadhiApp()
                }
            }
        }
    }
}