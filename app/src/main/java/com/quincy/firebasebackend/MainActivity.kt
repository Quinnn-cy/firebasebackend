package com.quincy.firebasebackend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.quincy.firebasebackend.navigation.AppNavHost
import com.quincy.firebasebackend.ui.theme.FirebasebackendTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirebasebackendTheme {
                AppNavHost()
            }
        }
    }
}
