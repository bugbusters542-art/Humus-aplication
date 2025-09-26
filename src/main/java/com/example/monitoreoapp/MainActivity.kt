package com.example.monitoreoapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
//import com.example.monitoreoapp.RegistroActivityScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaCarga()
        }
    }
}

@Composable
fun PantallaCarga() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        delay(3000)
        // Usar el Intent clásico más Compose-friendly
        //val intent = Intent(context, RegisActivity::class.java)
        //context.startActivity(intent)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF388E3C)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Si tienes logo en drawable, descomenta esta línea:
            // Image(painter = painterResource(id = R.drawable.logo), contentDescription = null, modifier = Modifier.size(150.dp))
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Cargando...",
                fontSize = 24.sp,
                color = Color.White
            )
        }
    }
}