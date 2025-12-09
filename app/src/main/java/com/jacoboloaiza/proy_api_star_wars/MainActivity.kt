package com.example.proy_api_star_wars

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.proy_api_star_wars.ui.navigation.AppNavHost
import com.example.proy_api_star_wars.ui.theme.StarWarsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StarWarsTheme {
                AppNavHost()
            }
        }
    }
}
