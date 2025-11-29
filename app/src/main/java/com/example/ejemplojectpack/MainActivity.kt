package com.example.ejemplojectpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ejemplojectpack.ui.theme.EjemploJectPackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjemploJectPackTheme {
                Box(modifier = Modifier.fillMaxSize()) {
                    FondoImagen()
                    FormularioInteractivo(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

@Composable
fun FondoImagen() {
    Image(
        painter = painterResource(id = R.drawable.img), // asegúrate de tener img.png en res/drawable
        contentDescription = "Imagen de fondo",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun FormularioInteractivo(modifier: Modifier = Modifier) {
    var texto by remember { mutableStateOf("") }
    var texto2 by remember { mutableStateOf("") }
    var texto3 by remember { mutableStateOf("") }
    var check by remember { mutableStateOf(false) }
    var sw by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // BasicTextField (foundation): usa onValueChange: (String) -> Unit
        BasicTextField(
            value = texto,
            onValueChange = { nuevoTexto: String -> texto = nuevoTexto },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        // Material3 TextField
        TextField(
            value = texto2,
            onValueChange = { nuevo: String -> texto2 = nuevo },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Entrada 2") }
        )

        // Material3 OutlinedTextField
        OutlinedTextField(
            value = texto3,
            onValueChange = { nuevo: String -> texto3 = nuevo },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Entrada 3") }
        )

        Button(onClick = { /* Acción */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Aceptar")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = check,
                onCheckedChange = { nuevoCheck: Boolean -> check = nuevoCheck }
            )
            Text(text = if (check) "Activado" else "Desactivado")
        }

        androidx.compose.material3.Switch(
            checked = sw,
            onCheckedChange = { nuevo: Boolean -> sw = nuevo }
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    EjemploJectPackTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            FondoImagenPreview()   // usamos una versión segura para preview
            FormularioInteractivo(modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
fun FondoImagenPreview() {
    TODO("Not yet implemented")
}