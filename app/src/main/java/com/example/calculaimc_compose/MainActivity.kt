package com.example.calculaimc_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculaimc_compose.ui.theme.CalculaIMCcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculaIMCcomposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculaIMCScreen(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculaIMCScreen(name: String, modifier: Modifier = Modifier) {

    var peso by remember { mutableStateOf("")}
    var altura by remember { mutableStateOf("")}



    Column {
        Text(
            text = "Peso:",
            modifier = Modifier.padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
        )
        OutlinedTextField(
            value = peso,
            onValueChange = {peso = it},
            label = { Text("Peso em KG")},
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()

        )

        Text(
            text = "Altura:",
            modifier = Modifier.padding(8.dp)
        )
        OutlinedTextField(
            value = altura,
            onValueChange = {altura = it},
            label = { Text("Altura em Metro")},
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )
        Text(
            text = "Resultado",
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = "0.0",
            modifier = Modifier.padding(8.dp)
        )
        Row {
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.padding(8.dp)
            ) { Text("Calcular") }

            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.padding(8.dp)
            ) {Text("Limpar")}
        }

    }
}

@Preview(showBackground = true)
@Composable
fun CalculaIMCScreenPreview() {
    CalculaIMCcomposeTheme {
        CalculaIMCScreen("Android")
    }
}