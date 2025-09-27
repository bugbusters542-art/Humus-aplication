package com.example.monitoreoapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeSugerenciasScreen(
    items: List<Painter?> = List(8) { null }, // lista completa de cuadros
    onItemClick: (index: Int) -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onReportesClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF9D9D9D))
            .padding(12.dp)
    ) {
        // Barra superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Sugerencias",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF111111),
                modifier = Modifier.padding(start = 8.dp)
            )
            Row {
                IconButton(onClick = onNotificacionesClick) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notificaciones", tint = Color.Black)
                }
                IconButton(onClick = onMenuClick) {
                    Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Grid 2x2 con scroll horizontal
        Grid2x2Scroll(items = items, onItemClick = onItemClick)

        Spacer(modifier = Modifier.height(18.dp))

        // Zona de reportes
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clickable { onReportesClick() },
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.38f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                        )
                    )
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(
                        "Zona de Reportes",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        color = Color(0xFF222222)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(Color(0xFFF8F8F9).copy(alpha = 0.7f))
                            .border(BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.25f)), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Gráficos / Contenido", color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun Grid2x2Scroll(
    items: List<Painter?>,
    onItemClick: (index: Int) -> Unit = {}
) {
    val chunkedItems = items.chunked(4) // cada "página" 4 elementos (2x2)

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 12.dp)
    ) {
        itemsIndexed(chunkedItems) { pageIndex, pageItems ->
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Fila 1
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    for (i in 0 until 2) {
                        val idx = i
                        val painter = pageItems.getOrNull(idx)
                        CuadroFijo(painter) { onItemClick(pageIndex * 4 + idx) }
                    }
                }
                // Fila 2
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    for (i in 2 until 4) {
                        val idx = i
                        val painter = pageItems.getOrNull(idx)
                        CuadroFijo(painter) { onItemClick(pageIndex * 4 + idx) }
                    }
                }
            }
        }
    }
}

@Composable
fun CuadroFijo(
    painter: Painter?,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .size(120.dp)
            .clickable { onClick() }
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (painter != null) {
                Image(
                    painter = painter,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().padding(8.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFEFEFF0)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Foto", color = Color.Gray)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeSugerenciasScreenPreview() {
    val demoList: List<Painter?> = List(8) { null }
    Surface {
        HomeSugerenciasScreen(
            items = demoList,
            onItemClick = { index -> /* click */ }
        )
    }
}