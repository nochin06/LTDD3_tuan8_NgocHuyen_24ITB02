package com.example.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab8.ui.theme.Lab8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab8Theme {
                Mynavigation()
            }
        }
    }
}

@Composable
fun Mynavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Signin.route) {
        composable(Screen.Signin.route) { SignInScreen(navController) }
        composable(Screen.Signup.route) { SignUpScreen(navController) }
        composable(Screen.Home.route) { HomeScreen(navController) }
    }
}