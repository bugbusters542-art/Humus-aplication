package com.example.aplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.IconButton
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.selects.select


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                            containerColor = Color (0xFFBBDEFB)
                ) { innerPadding ->
                    ContenedorCentrado(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                    )
                }

            }
        }
    }
}


@Composable
fun ContenedorCentrado(modifier: Modifier = Modifier){
    var selectedTabIndex by remember { mutableStateOf(0)}
    var isExpanded by remember { mutableStateOf(false) }
    var contenedoresAdicionales by  remember { mutableStateOf(listOf<String>())}

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Modulos de cosecha y poscosceha",
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.Black
        )
        TabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = Modifier.fillMaxWidth(0.8f),
            indicator = { tabPositions ->
                Box(
                    modifier = Modifier
                        .tabIndicatorOffset(tabPositions[selectedTabIndex])
                        .height(1.dp)
                        .background(Color.Yellow)
                )
            },
                divider = {}
        ){
            Tab(
                selected = selectedTabIndex == 0,
                onClick = {selectedTabIndex = 0},
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {Text (
                    "Módulo de Cosecha", color = if (selectedTabIndex == 0) Color.Blue else Color.Gray
            )
            }
            Tab(
                selected = selectedTabIndex == 1,
                onClick = {selectedTabIndex = 1},
                modifier = Modifier.padding(horizontal = 16.dp)
            ){ Text (
                "Módulo de Cosecha", color = if (selectedTabIndex == 0) Color.Blue else Color.Gray
            )
            }

        }
        when (selectedTabIndex){
            0 -> {
                Card (
                    modifier = Modifier
                        .size(width = 300.dp, height = 150.dp)
                        .padding(bottom = 16.dp)
                        .border(
                            width = 2.dp,
                            color = Color.Black,
                            shape = MaterialTheme.shapes.medium
                        )
                    .clickable(onClick = {isExpanded = !isExpanded}),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(Color.White)
                ){

                }
                Card (
                    modifier = Modifier
                        .size(width = 300.dp, height = 150.dp)
                        .padding(bottom = 16.dp)
                        .border(
                            width = 2.dp,
                            color = Color.Black,
                            shape = MaterialTheme.shapes.medium
                        ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(Color.White)
                ){  }

                Card (
                    modifier = Modifier
                        .size(width = 300.dp, height = 50.dp)
                        .padding(top = 16.dp)
                        .border(
                            width = 1.dp,
                            color = Color.Transparent,
                            shape = RoundedCornerShape(0.dp)
                        )
                        .clickable{ contenedoresAdicionales = contenedoresAdicionales+ "Nuevo Contenedor"},
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    colors = CardDefaults.cardColors(Color.Transparent)
                ){
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ){
                        IconButton(
                            onClick = { contenedoresAdicionales = contenedoresAdicionales + "Nuevo Contenedor"},
                                      modifier = Modifier.alpha(0.5f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Añadir contenedor",
                                tint = Color.Black
                            )
                        }
                    }
                }
                contenedoresAdicionales.forEach { _ ->
                    Card(
                        modifier = Modifier
                            .size(width = 300.dp, height = 150.dp)
                            .padding(bottom = 16.dp)
                            .border(
                                width = 2.dp,
                                color = Color.DarkGray,
                                shape = MaterialTheme.shapes.medium
                            ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFFFF))
                    ){ }
                }
            }
            1 ->{
                Text(
                    text = "Contenido de Módulo de Post Cosecha",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black
                )
            }
        }


    }
    AnimatedVisibility(
        visible = isExpanded,
        enter = fadeIn(animationSpec = tween (durationMillis = 300)),
        exit = fadeOut(animationSpec = tween (durationMillis = 300))
    ){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha =0.5f)),
            contentAlignment = Alignment.Center
        ){
            Card (
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .fillMaxHeight(0.9f)
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ){
                Text(
                    text = "Detalles de Modúlo de Cosecha",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black

                )
            }
        }

    }

}



@Preview(showBackground = true)
@Composable
fun ContenedorCentradoPreview(){
    MaterialTheme {
        ContenedorCentrado()
    }
}


