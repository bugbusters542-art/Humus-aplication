package com.example.monitoreoapp

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState

// **ATENCIÓN:** Se elimina la línea problemática y las variables de color mal escritas.
// Ahora usamos el objeto 'AppColors' y el 'data class' SugerenciaUiItem.

// **IMPORTANTE:** Si SugerenciaUiItem no está en este archivo, debes importarlo
// (asumo que está en SugerenciasViewModel.kt, pero lo defino aquí temporalmente
// para que el compilador sepa qué es y puedas acceder a 'titulo' y 'resourceId').

// Si ya lo tienes definido en otro archivo, ¡elimina esta re-declaración!
data class SugerenciaUiItem(
    val id: String,
    val titulo: String,
    val resourceId: Int
)

// =================================================================
// 1. COMPONENTE PRINCIPAL CON MENÚ (Conectado al ViewModel)
// =================================================================

@Composable
fun HomeSugerenciasScreenConMenu(
    // Inyectamos el ViewModel automáticamente
    sugerenciasViewModel: HomeActivityViewModel = viewModel(),
    onItemClick: (index: Int) -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onReportesClick: () -> Unit = {}
) {
    // Recolectamos el estado de las sugerencias (Lista de SugerenciaUiItem)
    val data: List<SugerenciaUiItem> by sugerenciasViewModel.sugerenciasUi.collectAsState()

    var menuVisible by remember { mutableStateOf(false) }

    // --- Lógica del Drawer ---
    val drawerWidth = 280.dp
    val offsetX by animateDpAsState(
        targetValue = if (menuVisible) 0.dp else drawerWidth,
        animationSpec = tween(durationMillis = 300),
        label = "MenuOffsetAnimation"
    )

    Box(modifier = Modifier.fillMaxSize()) {

        // --- Contenido principal (La pantalla Sugerencias) ---
        HomeSugerenciasScreen(
            itemsData = data, // ¡Pasamos los datos reales del ViewModel!
            onItemClick = onItemClick,
            onNotificacionesClick = onNotificacionesClick,
            onMenuClick = { menuVisible = true }, // Acción para abrir el menú
            onReportesClick = onReportesClick
        )

        // --- Overlay Difuso (Sombra en el fondo) ---
        if (menuVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { menuVisible = false } // Cierra el menú al tocar fuera
            )
        }

        // --- Drawer deslizable (El menú lateral) ---
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .width(drawerWidth)
                .align(Alignment.CenterEnd)
                .offset(x = offsetX)
                .background(Color.White)
                .shadow(8.dp, RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp))
                .padding(top = 16.dp, end = 16.dp)
        ) {
            // ... (Ícono de Cerrar 'X', Imagen de Perfil y Opciones de Menú) ...
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                IconButton(onClick = { menuVisible = false }) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Cerrar Menú",
                        tint = Color.Black.copy(alpha = 0.8f),
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    // USANDO AppColors
                    .background(AppColors.ProfileYellow)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = "Ícono de Perfil de Usuario",
                    // USANDO AppColors
                    tint = AppColors.PrimaryTextColor,
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- Opciones de Menú ---
            MinimalistDrawerMenuItem("Tú perfil") { /* TODO: Implementar navegación */ }
            Divider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(modifier = Modifier.height(8.dp))

            MinimalistDrawerMenuItem("Tú propiedad") { /* TODO: Implementar navegación */ }
            Divider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}


// =================================================================
// NUEVO COMPONENTE PARA ITEMS DE MENÚ MINIMALISTAS
// =================================================================
@Composable
fun MinimalistDrawerMenuItem(text: String, onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 10.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
    }
}


// =================================================================
// 2. DEFINICIÓN DE LA PANTALLA SUGERENCIAS (Adaptada a SugerenciaUiItem)
// =================================================================

@Composable
fun HomeSugerenciasScreen(
    // Ahora espera List<SugerenciaUiItem> (la clase de datos de tu ViewModel)
    itemsData: List<SugerenciaUiItem> = emptyList(),
    onItemClick: (index: Int) -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onReportesClick: () -> Unit = {}
) {
    // Mapeamos los recursos de imagen usando el resourceId del ViewModel
    val items: List<Painter> = itemsData.map {
        // Se corrige el acceso a las propiedades 'resourceId' y 'titulo'
        painterResource(id = if (it.resourceId != 0) it.resourceId else android.R.drawable.ic_menu_gallery)
    }

    val backgroundBrush = Brush.verticalGradient(
        // USANDO AppColors
        colors = listOf(AppColors.LighterGreenGradient, AppColors.DarkGreenBackground, AppColors.DarkerGreenGradient)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp)
    ) {
        // --- Barra Superior (Menú y Notificaciones) ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Icono de Menú (Izquierda)
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = "Abrir menú lateral", tint = AppColors.PrimaryTextColor.copy(alpha = 0.85f))
            }
            // Espaciador para separar los iconos
            Spacer(modifier = Modifier.weight(1f))
            // Icono de Notificaciones (Derecha)
            IconButton(onClick = onNotificacionesClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Ver notificaciones", tint = AppColors.PrimaryTextColor.copy(alpha = 0.85f))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- Título Sugerencias ---
        Text(
            text = "Sugerencias",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            // USANDO AppColors
            color = AppColors.PrimaryTextColor,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // --- Grid 2x2 Fijo ---
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Fila 1
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                items.getOrNull(0)?.let { CuadroSugerencia(it, itemsData.getOrNull(0)?.titulo ?: "Cargando...") { onItemClick(0) } }
                items.getOrNull(1)?.let { CuadroSugerencia(it, itemsData.getOrNull(1)?.titulo ?: "Cargando...") { onItemClick(1) } }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Sección Más...
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Más...",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    // USANDO AppColors
                    color = AppColors.PrimaryTextColor
                )
                Box(
                    modifier = Modifier.size(24.dp).border(1.dp, AppColors.PrimaryTextColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("+", color = AppColors.PrimaryTextColor, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Fila 2
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                items.getOrNull(2)?.let { CuadroSugerencia(it, itemsData.getOrNull(2)?.titulo ?: "Cargando...") { onItemClick(2) } }
                items.getOrNull(3)?.let { CuadroSugerencia(it, itemsData.getOrNull(3)?.titulo ?: "Cargando...") { onItemClick(3) } }
            }
        }
    }
}

// =================================================================
// 3. COMPONENTE CUADRO SUGERENCIA
// =================================================================
@Composable
fun CuadroSugerencia(
    painter: Painter,
    titulo: String,
    onClick: () -> Unit = {}
) {
    val cardModifier = Modifier
        .width(160.dp)
        .height(160.dp)
        .clickable { onClick() }
        .clip(RoundedCornerShape(12.dp))

    Card(
        modifier = cardModifier,
        shape = RoundedCornerShape(12.dp),
        // USANDO AppColors
        colors = CardDefaults.cardColors(containerColor = AppColors.CardBackgroundGlass),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = titulo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    // USANDO AppColors
                    color = AppColors.PrimaryTextColor,
                    lineHeight = 16.sp
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    Image(
                        painter = painter,
                        contentDescription = null, // Imagen decorativa
                        modifier = Modifier.size(70.dp).padding(4.dp),
                        alignment = Alignment.BottomEnd
                    )
                }
            }
        }
    }
}

// --- PREVIEW ---
@Preview(showBackground = true)
@Composable
fun PreviewHomeConMenu() {
    // USANDO AppColors
    Surface(color = AppColors.DarkGreenBackground) {
        HomeSugerenciasScreenConMenu()
    }
}