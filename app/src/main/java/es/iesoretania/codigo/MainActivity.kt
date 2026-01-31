package es.iesoretania.codigo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            PantallaAsignaturas()
        }
    }
}
@Composable
fun PantallaAsignaturas() {

    // Variable de estado que guarda la asignatura seleccionada
    // remember mantiene el valor mientras la pantalla está activa
    var asignaturaSeleccionada by remember { mutableStateOf("Ninguna") }

    // Lista de asignaturas que se mostrarán
    val asignaturas = listOf(
        "Matemáticas",
        "Historia",
        "Física",
        "Literatura",
        "Inglés"
    )

    // Columna principal que organiza los elementos en vertical
    Column(
        modifier = Modifier
            .fillMaxSize()      // Ocupa toda la pantalla
            .padding(16.dp),    // Margen exterior
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Texto que muestra la asignatura elegida
        Text(
            text = "Asignatura elegida: $asignaturaSeleccionada",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )

        // Espacio vertical entre elementos
        Spacer(modifier = Modifier.height(16.dp))

        // Lista desplazable (scroll) de asignaturas
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Recorre la lista de asignaturas
            items(asignaturas) { asignatura ->

                // Tarjeta para cada asignatura
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        // Detecta el click sobre la tarjeta
                        .clickable {
                            asignaturaSeleccionada = asignatura
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = Color.LightGray
                    )
                ) {

                    // Texto con el nombre de la asignatura
                    Text(
                        text = asignatura,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        fontSize = 36.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
