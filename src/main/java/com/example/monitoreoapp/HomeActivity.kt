package com.example.monitoreoapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeSugerenciasScreen(
    cuadrosFila1: List<Painter?> = listOf(null, null, null),
    cuadrosFila2: List<Painter?> = listOf(null, null, null),
    onCuadroClick: (Int, Int) -> Unit = { _, _ -> },
    onMasClick: () -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onMenuClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD2D2D2))
            .padding(0.dp)
    ) {
        // Barra superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(Color.Transparent)
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(Modifier.width(10.dp))
            Row {
                IconButton(onClick = onNotificacionesClick) {
                    Icon(Icons.Filled.Notifications, contentDescription = "Notificaciones", tint = Color.Black)
                }
                IconButton(onClick = onMenuClick) {
                    Icon(Icons.Filled.Menu, contentDescription = "Menú", tint = Color.Black)
                }
            }
        }

        // Título
        Text(
            text = "Sugerencias",
            color = Color.Black,
            fontSize = 18.sp,
            modifier = Modifier.padding(start = 24.dp, bottom = 6.dp)
        )

        // Fila 1
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 8.dp, top = 6.dp)
                .height(106.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            cuadrosFila1.forEachIndexed { index, icon ->
                CuadroCard(
                    painter = icon,
                    onClick = { onCuadroClick(0, index) }
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            // Botón "Más"
            MasCard(onClick = onMasClick)
        }

        // Fila 2
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 8.dp, top = 6.dp)
                .height(106.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            cuadrosFila2.forEachIndexed { index, icon ->
                CuadroCard(
                    painter = icon,
                    onClick = { onCuadroClick(1, index) }
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            // Botón "Más"
            MasCard(onClick = onMasClick)
        }
    }
}

@Composable
fun CuadroCard(
    painter: Painter?,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .size(96.dp)
            .background(Color.Transparent),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            if (painter != null) {
                Image(
                    painter = painter,
                    contentDescription = "Icono",
                    modifier = Modifier.size(52.dp)
                )
            } else {
                // Placeholder cuando no hay imagen
                Box(
                    Modifier
                        .size(52.dp)
                        .background(Color(0xFFE0E0E0), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Foto", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun MasCard(onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .size(96.dp)
            .background(Color.White, shape = RoundedCornerShape(18.dp))
            .padding(8.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Más", fontSize = 13.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(2.dp))
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(Color(0xFFEEEEEE), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("+", color = Color.Black, fontSize = 20.sp)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeSugerenciasScreenPreview() {
    HomeSugerenciasScreen(
        cuadrosFila1 = listOf(null, null, null),
        cuadrosFila2 = listOf(null, null, null)
        // Para probar imágenes, pon painterResource(id = R.drawable.tu_icono) en vez de null
    )
}