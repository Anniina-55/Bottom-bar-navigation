package com.example.bottom_navigation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
import com.example.bottom_navigation.navigation.TopBar
import com.example.bottom_navigation.navigation.BottomnBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavigationApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        // has top bar property
        topBar = { TopBar() },
        bottomBar = { BottomnBar(navController) }
    ) { innerPadding ->
           val modifier = Modifier.padding(innerPadding)

        NavHost (
            navController = navController,
            startDestination = "home"
        ) {
            composable(route = "home") {
                MainScreen(modifier)
            }
            composable()
        }
    }

}

