package com.example.btvn_tuan5_bai2
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Bai2_DataFlowNavigation()
        }
    }
}

@Composable
fun Bai2_DataFlowNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "screen_1_email") {
        composable("screen_1_email") {
            ForgotPasswordScreen(navController)
        }
        composable("screen_2_verify/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: "No Email"
            VerifyCodeScreen(navController, email)
        }
        composable("screen_3_create_pass/{email}/{code}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val code = backStackEntry.arguments?.getString("code") ?: ""
            CreatePasswordScreen(navController, email, code)
        }
        composable("screen_4_confirm/{email}/{code}/{pass}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val code = backStackEntry.arguments?.getString("code") ?: ""
            val pass = backStackEntry.arguments?.getString("pass") ?: ""
            ConfirmScreen(navController, email, code, pass)
        }
    }
}
@Composable
fun AppHeader(navController: NavController, showBack: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            if (showBack) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF0066CC))
                }
            }
        }
        Image(painterResource(R.drawable.logo_uth), contentDescription = null, modifier = Modifier.size(100.dp))
        Text("UTH SmartTasks", color = Color(0xFF0066CC), fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun ForgotPasswordScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        AppHeader(navController, showBack = false)

        Text("Forget Password?", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Enter your Email to send verification code", color = Color.Gray, modifier = Modifier.padding(vertical = 10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Your Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if(email.isNotEmpty()) navController.navigate("screen_2_verify/$email")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0066CC))
        ) { Text("Next") }
    }
}

@Composable
fun VerifyCodeScreen(navController: NavController, email: String) {
    var code by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        AppHeader(navController, showBack = true)

        Text("Verify Code", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Enter the code we sent to $email", color = Color.Gray, modifier = Modifier.padding(vertical = 10.dp))

        OutlinedTextField(
            value = code,
            onValueChange = { code = it },
            label = { Text("Code (ex: 1234)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if(code.isNotEmpty()) navController.navigate("screen_3_create_pass/$email/$code")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0066CC))
        ) { Text("Next") }
    }
}
@Composable
fun CreatePasswordScreen(navController: NavController, email: String, code: String) {
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        AppHeader(navController, showBack = true)

        Text("Create new password", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Your new password must be different", color = Color.Gray, modifier = Modifier.padding(vertical = 10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("New Password") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                if(password.isNotEmpty() && password == confirmPassword) {
                    navController.navigate("screen_4_confirm/$email/$code/$password")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0066CC))
        ) { Text("Next") }
    }
}
@Composable
fun ConfirmScreen(navController: NavController, email: String, code: String, pass: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        AppHeader(navController, showBack = true)

        Text("Confirm", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("We are here to help you!", color = Color.Gray, modifier = Modifier.padding(vertical = 10.dp))
        OutlinedTextField(value = email, onValueChange = {}, label = { Text("Email") }, readOnly = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = code, onValueChange = {}, label = { Text("Code") }, readOnly = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = pass, onValueChange = {}, label = { Text("Password") }, readOnly = true, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { /* Nút Submit: Có thể navigate về Home hoặc hiện Toast */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0066CC))
        ) { Text("Submit") }
    }
}