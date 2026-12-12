package com.example.viikkoteht4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.viikkoteht4.ui.theme.screens.ScaffoldApp
import com.example.viikkoteht4.ui.theme.Viikkoteht4Theme
    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()

            setContent {
                Viikkoteht4Theme {
                    ScaffoldApp()
                }
            }
        }
    }
