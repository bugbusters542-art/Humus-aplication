package com.example.monitoreoapp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HomeSugerenciasScreenConMenu(
    items: List<Painter?> = List(8) { null },
    onItemClick: (index: Int) -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onReportesClick: () -> Unit = {}
) {
    var menuVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        // Contenido principal
        HomeSugerenciasScreen(
            items = items,
            onItemClick = onItemClick,
            onNotificacionesClick = onNotificacionesClick,
            onMenuClick = { menuVisible = true },
            onReportesClick = onReportesClick
        )

        // Fondo difuso verde cuando el menú está activo
        if (menuVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xAA00FF00)) // verde difuso
                    .clickable { menuVisible = false } // cerrar menú al tocar fuera
            )
        }

        // Drawer deslizable desde la derecha
        val drawerWidth = 280.dp
        val offsetX by animateDpAsState(
            targetValue = if (menuVisible) 0.dp else drawerWidth,
            animationSpec = tween(durationMillis = 300)
        )

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .width(drawerWidth)
                .offset(x = offsetX)
                .background(Color.White)
                .shadow(8.dp, RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp))
                .padding(16.dp)
        ) {
            // --- Cabecera ---
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Imagen de perfil
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.Gray) // puedes reemplazar por tu imagen
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text("Nombre Usuario", fontSize = 18.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                Text("Nombre de la Finca", fontSize = 14.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- Botones ---
            DrawerMenuItem("Tu perfil") { /* acción */ }
            Divider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
            DrawerMenuItem("Tu terreno") { /* acción */ }
            Divider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
            DrawerMenuItem("Ajustes") { /* acción */ }
            Divider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
            DrawerMenuItem("Ayuda y soporte") { /* acción */ }
        }
    }
}

@Composable
fun DrawerMenuItem(text: String, onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(text, fontSize = 16.sp, color = Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeConMenu() {
    HomeSugerenciasScreenConMenu()
}
