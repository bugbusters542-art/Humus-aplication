package com.example.monitoreoapp

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*,
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomePageScreen() {
    val verticalScroll = rememberScrollState()
    val horizontalScroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(verticalScroll)
            .padding(16.dp)
    ) {
        // Titulo o barra superior
        Text(
            text = "Sugerencias",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Fila de opciones con scroll lateral
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(horizontalScroll),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Reemplaza estos con tus propios "cuadritos" y contenido
            OptionCard("Cultivos")
            OptionCard("Químicos")
            OptionCard("Inventario")
            OptionCard("Animales")
            OptionCard("Suelo")
            OptionCard("Maquinaria")
            // ... agrega más opciones aquí
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Más contenido con scroll vertical (puedes poner lo que quieras abajo)
        Column {
            Text(
                text = "Reportes",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            // Ejemplo de tarjetas de reporte
            ReportCard("Reporte de cultivos")
            ReportCard("Reporte de gastos")
            ReportCard("Reporte de clima")
            // ... agrega más contenido aquí
        }
    }
}

@Composable
fun OptionCard(text: String) {
    Box(
        modifier = Modifier
            .size(120.dp, 120.dp)
            .background(Color.White, shape = RoundedCornerShape(16.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color(0xFF388E3C))
    }
}

@Composable
fun ReportCard(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color.White, shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
            .padding(bottom = 10.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(text = text, color = Color(0xFF4CAF50))
    }
}