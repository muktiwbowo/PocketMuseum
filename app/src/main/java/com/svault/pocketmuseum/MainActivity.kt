package com.svault.pocketmuseum

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.svault.pocketmuseum.core.navigation.PocketMuseumNavigation
import com.svault.pocketmuseum.core.theme.PocketMuseumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketMuseumTheme {
                PocketMuseumNavigation()
            }
        }
    }
}