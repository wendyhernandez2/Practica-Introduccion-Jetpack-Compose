
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

fun main() {
    ComposeViewport(document.body!!) {
        App()
    }
}

@Composable
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            TarjetaInfo(
                titulo = "Programación",
                descripcion = "Aprendizaje de Kotlin y desarrollo de aplicaciones."
            )

            TarjetaInfo(
                titulo = "Bases de datos",
                descripcion = "Organización y consulta de información."
            )

            TarjetaInfo(
                titulo = "Redes",
                descripcion = "Comunicación entre dispositivos y sistemas."
            )
        }
    }
}

@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(text = descripcion)
        }
    }
}
