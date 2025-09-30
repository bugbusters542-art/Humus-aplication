package com.example.monitoreoapp

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    onBackClick: () -> Unit = {} // Para manejar la navegación de vuelta
) {
    // Estados para los campos de texto
    var nombre by remember { mutableStateOf("Javier") }
    var apellido by remember { mutableStateOf("Montalvan") }
    var nombreUsuario by remember { mutableStateOf("Montalvan") }
    var correo by remember { mutableStateOf("montalvanjav@gmail.com") }

    Scaffold(
        topBar = {
            // Barra superior con botón de regreso
            TopAppBar(
                title = { /* No hay título aquí directamente, el título está en el diseño */ },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Volver atrás",
                            // USANDO AppColors
                            tint = AppColors.PrimaryTextColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent // Fondo transparente para que se vea el degradado
                )
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White) // Fondo blanco para la mayor parte de la pantalla
                    .padding(paddingValues), // Aplica el padding de la TopAppBar
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // --- Sección Superior con Degradado y Curva ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp) // Altura del área con degradado
                        .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp)) // Forma curva inferior
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(AppColors.LighterGreenGradient, AppColors.DarkGreenBackground, AppColors.DarkerGreenGradient) // USANDO AppColors
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Editar tu perfil",
                        // USANDO AppColors
                        color = AppColors.PrimaryTextColor,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.offset(y = (-40).dp) // Ajusta la posición del texto
                    )
                }

                // --- Icono de Perfil Grande y Amarillo ---
                Box(
                    modifier = Modifier
                        .offset(y = (-80).dp) // Superpone el icono sobre la sección de degradado
                        .size(120.dp)
                        .clip(CircleShape)
                        // USANDO AppColors
                        .background(AppColors.ProfileYellow)
                        .align(Alignment.CenterHorizontally),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        // Placeholder
                        painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                        contentDescription = "Ícono de Perfil de Usuario",
                        // USANDO AppColors
                        tint = AppColors.PrimaryTextColor,
                        modifier = Modifier.size(70.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp).offset(y = (-80).dp)) // Espaciador ajustado

                // --- Campos de Texto ---
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .offset(y = (-80).dp), // Ajusta todos los campos hacia arriba
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ProfileInputField(
                        label = "Nombre",
                        value = nombre,
                        onValueChange = { nombre = it }
                    )
                    ProfileInputField(
                        label = "Apellido",
                        value = apellido,
                        onValueChange = { apellido = it }
                    )
                    ProfileInputField(
                        label = "Nombre de usuario",
                        value = nombreUsuario,
                        onValueChange = { nombreUsuario = it }
                    )
                    ProfileInputField(
                        label = "Correo",
                        value = correo,
                        onValueChange = { correo = it }
                    )
                }
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            // *** CORRECCIÓN FINAL para Material 3 usando OutlinedTextFieldDefaults.colors ***
            colors = OutlinedTextFieldDefaults.colors(
                // Establecemos el color del borde y el cursor
                focusedBorderColor = AppColors.DarkGreenBackground, // USANDO AppColors
                unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f),
                cursorColor = AppColors.DarkGreenBackground, // USANDO AppColors
                // Establecemos el color de fondo a blanco
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            textStyle = LocalTextStyle.current.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewEditProfileScreen() {
    Surface(color = Color.White) {
        EditProfileScreen()
    }
}