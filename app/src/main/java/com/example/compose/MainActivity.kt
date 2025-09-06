package com.example.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import com.example.compose.ui.theme.ComposeTheme
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api



@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("sames_o2") },
                            navigationIcon = {
                                IconButton(onClick = { /* orqaga */ }) {
                                    Icon(Icons.Default.ArrowBack, contentDescription = "Menu")
                                }
                            }
                        )
                    }

                ) { paddingValues ->
                   ChatList(paddingValues)
                }
            }
        }
    }
}