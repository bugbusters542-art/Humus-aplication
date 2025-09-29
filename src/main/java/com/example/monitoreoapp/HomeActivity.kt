package com.example.monitoreoapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- DEFINIÇÃO DE CORES PERSONALIZADAS PARA O TEMA ---
// Baseado na imagem, definimos as cores mais próximas.
val DarkGreenBackground = Color(0xFF1B3D2B) // Cor escura principal
val DarkerGreenGradient = Color(0xFF11291A) // Cor mais escura do gradiente
val LighterGreenGradient = Color(0xFF33583F) // Cor mais clara do gradiente
val CardBackgroundGlass = Color.White.copy(alpha = 0.08f) // Fundo dos cartões (transparente)
val CardBorderColor = Color.White.copy(alpha = 0.2f) // Borda dos cartões
val PrimaryTextColor = Color.White // Texto dos títulos
val SecondaryTextColor = Color(0xFFCCCCCC) // Texto secundário (se necessário)

@Composable
fun HomeSugerenciasScreen(
    // Adicionamos um Recurso de Drawables para os ícones,
    // embora no Preview serão usados os mock-ups.
    items: List<Pair<String, Int?>> = mockSugerenciasData(),
    onItemClick: (index: Int) -> Unit = {},
    onNotificacionesClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
) {
    // Gradiente de fundo baseado na imagem
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(LighterGreenGradient, DarkGreenBackground, DarkerGreenGradient)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(horizontal = 16.dp) // Reduzimos o padding horizontal para que os cartões fiquem mais nas bordas
            .padding(top = 16.dp)
    ) {
        // --- Barra Superior (Notificações e Menu) ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End // Alinha Notificações e Menu à direita
        ) {
            // A campainha na imagem não tem um fundo, apenas o ícone
            IconButton(onClick = onNotificacionesClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Notificaciones", tint = Color.White.copy(alpha = 0.85f))
            }
            // O menu hambúrguer tem 3 linhas grossas, substituiremos pelo ícone padrão por enquanto
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White.copy(alpha = 0.85f))
            }
        }

        Spacer(modifier = Modifier.height(8.dp)) // Espaço após a barra superior

        // --- Título Sugerencias ---
        Text(
            text = "Sugerencias",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryTextColor,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // --- Grid 2x2 Fixo (Ajustado para se parecer com a imagem) ---
        // A primeira seção (Sugerencias) é fixa, sem LazyRow, pois só tem 4 itens visíveis.
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Fila 1
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                val item1 = items.getOrNull(0)
                val item2 = items.getOrNull(1)
                item1?.let { CuadroSugerencia(it.first, it.second, true) { onItemClick(0) } }
                item2?.let { CuadroSugerencia(it.first, it.second, true) { onItemClick(1) } }
            }
            Spacer(modifier = Modifier.height(16.dp)) // Aumenta o espaço entre as caixas

            // --- Seção Mais... (Adaptando a estrutura) ---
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
                    color = PrimaryTextColor
                )
                // Ícone de adição
                Icon(
                    painter = painterResource(id = R.drawable.logo), // Assumindo que você tem um ícone de '+' chamado ic_add_circle
                    contentDescription = "Mais Opções",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Fila 2 (A parte de "Mais...")
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                val item3 = items.getOrNull(2)
                val item4 = items.getOrNull(3)
                item3?.let { CuadroSugerencia(it.first, it.second, false) { onItemClick(2) } }
                item4?.let { CuadroSugerencia(it.first, it.second, false) { onItemClick(3) } }
            }
        }

        // Espaçador para empurrar o conteúdo restante para baixo (se houver)
        Spacer(modifier = Modifier.height(16.dp))
        // O restante da tela é preenchido com a cor de fundo, como na imagem
    }
}

// --- Componente para cada "Cuadro" ---
@Composable
fun CuadroSugerencia(
    titulo: String,
    iconResource: Int?,
    isFirstSection: Boolean, // Controla o estilo visual entre a primeira e segunda seção
    onClick: () -> Unit = {}
) {
    val cardModifier = Modifier
        .width(160.dp) // Largura fixa para se ajustar à tela com espaçamentos
        .height(160.dp) // Altura fixa para ser um quadrado
        .clickable { onClick() }
        .clip(RoundedCornerShape(12.dp)) // Arredondamento das bordas

    val cardBackgroundColor = if (isFirstSection) {
        CardBackgroundGlass // Fundo mais transparente/vidrado para a primeira seção
    } else {
        CardBackgroundGlass.copy(alpha = 0.2f) // Fundo um pouco mais opaco para a segunda seção
    }

    Card(
        modifier = cardModifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp), // Sem sombra visível
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp) // Padding interno
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Título na parte superior
                Text(
                    text = titulo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryTextColor,
                    lineHeight = 16.sp // Evita quebra de linha feia
                )

                // Ícone/Imagem na parte inferior
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp), // Altura para o ícone
                    contentAlignment = Alignment.BottomEnd // Alinha o ícone à direita e ao fundo
                ) {
                    if (iconResource != null) {
                        Image(
                            painter = painterResource(id = iconResource),
                            contentDescription = null,
                            modifier = Modifier.size(70.dp).padding(4.dp),
                            alignment = Alignment.BottomEnd // Alinha a imagem dentro do Box
                        )
                    } else {
                        // Ícone de placeholder se o recurso não for encontrado (ex: no Preview)
                        Text("Ícone", color = SecondaryTextColor)
                    }
                }
            }
        }
    }
}

// --- Dados de Mockup (Simulando os títulos e ícones da imagem) ---
// É importante criar recursos (Drawables) para os ícones no seu projeto Android.
// Por exemplo: ic_calidad_terreno.xml, ic_humedad_terreno.xml, ic_tipos_cultivos.xml, ic_modulo_cosecha.xml
@Composable
fun mockSugerenciasData(): List<Pair<String, Int?>> {
    // Usaremos R.drawable.<nome_do_seu_arquivo>
    return listOf(
        Pair("Calidad del terreno", R.drawable.logo), // Crie este drawable
        Pair("Humedad del terreno", R.drawable.logo), // Crie este drawable
        Pair("Tipos de cultivos", R.drawable.logo), // Crie este drawable
        Pair("Modulo de cosecha\ny poscosecha", R.drawable.logo) // Crie este drawable
    )
}

// --- Preview para Visualização ---
@Preview(showBackground = true)
@Composable
fun HomeSugerenciasScreenPreview() {
    // Adicione os seus recursos de ícones (.xml ou .png) à pasta res/drawable
    // para que o preview funcione corretamente no Android Studio.
    Surface {
        HomeSugerenciasScreen()
    }
}