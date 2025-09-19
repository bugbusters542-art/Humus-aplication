  package com.example.aplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                            containerColor = Color (0xFFBBDEFB)) { innerPadding ->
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
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Card(
            modifier = Modifier
                .size(width = 320.dp, height = 650.dp)

                .border(
                    width = 2.dp,
                    color = Color.White,
                    shape = MaterialTheme.shapes.medium
                ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )

        ){
            Text(
                text = "Hello",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )
        }

        Button(
            onClick = {},
                modifier = Modifier
                    .padding(top = 16.dp)
                    .size(200.dp, 48.dp)
        ){
            Text(
                text = "presioname",
                style = MaterialTheme.typography.labelLarge
            )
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

