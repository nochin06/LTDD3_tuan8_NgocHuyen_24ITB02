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
fun SignUpScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    val firebaseAuth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        // alignment này giúp tất cả thành phần nằm ở chính giữa theo chiều ngang
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. Hình ảnh nhỏ ở trên cùng chính giữa
        Image(
            painter = painterResource(id = R.drawable.pizza),
            contentDescription = "Logo Pizza",
            modifier = Modifier
                .size(120.dp) // Chỉnh size nhỏ lại một chút cho cân đối
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )

        // 2. Tiêu đề nằm dưới hình ảnh
        Text(
            text = "CREATE ACCOUNT",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFB71C1C)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 3. Các ô nhập liệu
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        // 4. Nút bấm xử lý đăng ký [cite: 14, 15]
        Button(
            onClick = {
                val cleanEmail = email.trim() // Xóa khoảng trắng để tránh lỗi format [cite: 16]
                if (cleanEmail.isNotEmpty() && password.isNotEmpty()) {
                    firebaseAuth.createUserWithEmailAndPassword(cleanEmail, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(context, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
                                navController.navigate(Screen.Signin.route)
                            } else {
                                Toast.makeText(context, "Lỗi: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
        ) {
            Text("Sign Up", fontSize = 18.sp)
        }

        // Nút quay lại Sign In
        TextButton(onClick = { navController.navigate(Screen.Signin.route) }) {
            Text("Already have an account? Sign In", color = Color.Gray)
        }
    }
}