package com.example.lab8

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SignInScreen(navController: NavHostController) {
    // Khai báo các trạng thái lưu trữ email và mật khẩu
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- PHẦN CHÈN HÌNH ẢNH PIZZA --- [cite: 13]
        Image(
            painter = painterResource(id = R.drawable.pizza), // Gọi file pizza.png trong drawable
            contentDescription = "Pizza Logo",
            modifier = Modifier
                .size(200.dp) // Kích thước ảnh
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )

        // Tiêu đề chào mừng [cite: 13]
        Text(
            text = "Welcome Back PIZZERIA!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFB71C1C) // Màu đỏ đậm đặc trưng của Pizza
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Ô nhập Email [cite: 13, 15]
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Ô nhập Mật khẩu [cite: 13, 15]
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Nút Đăng nhập và xử lý Firebase [cite: 13, 15]
        Button(
            onClick = {
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    firebaseAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                // Chuyển hướng sang màn hình Home khi thành công
                                navController.navigate(Screen.Home.route)
                            } else {
                                // Hiển thị thông báo lỗi từ Firebase [cite: 15]
                                Toast.makeText(context, "Lỗi: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Toast.makeText(context, "Vui lòng không để trống thông tin!!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
        ) {
            Text("Sign In", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Nút chuyển sang màn hình Đăng ký [cite: 11, 13]
        TextButton(onClick = { navController.navigate(Screen.Signup.route) }) {
            Text(
                text = "Is it first for you? Sign Up now!",
                color = Color.DarkGray
            )
        }
    }
}