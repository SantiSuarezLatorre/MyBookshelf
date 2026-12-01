package com.santisuarez.mybookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.santisuarez.mybookshelf.navigation.NavigationWrapper
import com.santisuarez.mybookshelf.ui.theme.MyBookshelfTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyBookshelfTheme {
                NavigationWrapper()
            }
        }
    }
}
