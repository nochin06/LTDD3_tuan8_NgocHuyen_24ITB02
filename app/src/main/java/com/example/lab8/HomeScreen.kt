package com.example.lab8

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavHostController) {
    val firebaseAuth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- THÊM LOGO VÀO ĐÂY ĐỂ GIỐNG HÌNH 2 ---
        Image(
            painter = painterResource(id = R.drawable.pizza),
            contentDescription = "Logo Pizza",
            modifier = Modifier
                .size(150.dp) // Chỉnh kích thước cho giống hình 2
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = "PIZZERIA",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFB71C1C)
        )

        Text(
            text = "Delivering Deliciousness right to your door!",
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Button(
            onClick = { /* Xử lý đặt hàng */ },
            modifier = Modifier.width(200.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF336699))
        ) {
            Text("START ORDER")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Nút SignOut xử lý thoát tài khoản [cite: 18, 19]
        Button(
            onClick = {
                firebaseAuth.signOut()
                navController.navigate(Screen.Signin.route) {
                    popUpTo(Screen.Home.route) { inclusive = true }
                }
            },
            modifier = Modifier.width(150.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF336699))
        ) {
            Text("SignOut")
        }
    }
}