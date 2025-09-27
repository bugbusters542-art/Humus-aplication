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
import com.example.monitoreoapp.Registro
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

    // Lanzar efecto solo una vez al iniciar la pantalla
    LaunchedEffect(Unit) {
        delay(3000) // esperar 3 segundos
        // Intent a la siguiente pantalla: RegistroActivity
        val intent = Intent(context, Registro::class.java)
        context.startActivity(intent)
    }

    // Diseño de la pantalla
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF388E3C)), // fondo verde
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo arriba del texto
            // Asegúrate de tener un drawable llamado "logo.png" o cambia el nombre
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Cargando...",
                fontSize = 24.sp,
                color = Color.White
            )
        }
    }
}
