package com.example.monitoreoapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// --- COLORES BASADOS EN LA IMAGEN DE FONDO ---
val DarkGreBackground = Color(0xFF1B3D2B)
val YellowLightSpot = Color(0xFFEBC147).copy(alpha = 0.6f)
val YellowDarkButton = Color(0xFFFFC107) // Amarillo oscuro para el botón Continuar
val WhiteText = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SplashScreen()
        }
    }
}

@Composable
fun SplashScreen() {
    val context = LocalContext.current

    // Estado para controlar la navegación. Se establece a 'true' por tiempo o por clic.
    var navigateToNextScreen by remember { mutableStateOf(false) }

    // --- EFECTO LANZADO PARA NAVEGACIÓN ---
    LaunchedEffect(Unit) {
        // Opción 1: Navegación por tiempo.
        // Esperar 4 segundos. Si aún no hemos navegado (el botón no ha sido presionado), navegamos.
        delay(4000)
        if (!navigateToNextScreen) {
            navigateToNextScreen = true
        }
    }

    // Opción 2: Navegación por estado. Se ejecuta cuando 'navigateToNextScreen' cambia a true.
    LaunchedEffect(navigateToNextScreen) {
        if (navigateToNextScreen) {
            // Intent a la siguiente pantalla: RegistroActivity
            val intent = Intent(context, RegistroActivity::class.java)
            context.startActivity(intent)

            // Finalizar la Splash Screen
            (context as? ComponentActivity)?.finish()
        }
    }

    // --- DISEÑO (REPLICANDO LA ESTÉTICA DEGRADADA) ---
    val backgroundBrush = Brush.radialGradient(
        colors = listOf(YellowLightSpot, DarkGreBackground),
        center = androidx.compose.ui.geometry.Offset(x = 1f, y = 0f),
        radius = 1200f
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.logo4),
                contentDescription = "Logo Humus",
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Texto "Humus"
            Text(
                text = "Humus",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = WhiteText
            )

            // Espacio GRANDE para empujar el botón hacia la parte inferior
            Spacer(modifier = Modifier.height(180.dp))

            // --- BOTÓN "Continuar" (Reintroducido) ---
            Button(
                onClick = { navigateToNextScreen = true }, // Navegación inmediata al hacer clic
                modifier = Modifier
                    .fillMaxWidth(0.7f) // Ancho del 70%
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = YellowDarkButton),
                shape = RoundedCornerShape(28.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Text(
                    text = "Continuar",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkGreenBackground // Texto oscuro para contraste
                )
            }
        }
    }
}

// --- CLASE RegistroActivity DE EJEMPLO (DEBES CREARLA) ---
class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF004D40)) {
                Text(
                    text = "¡Pantalla de Registro!",
                    color = Color.White,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(32.dp)
                )
            }
        }
    }
}

// --- PREVIEW ---
@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    Surface {
        SplashScreen()
    }
}