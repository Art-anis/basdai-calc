package com.example.basdai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.basdai.ui.BasdaiApp
import com.example.basdai.ui.theme.BasdaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BasdaiTheme {
                BasdaiApp()
            }
        }
    }
}
