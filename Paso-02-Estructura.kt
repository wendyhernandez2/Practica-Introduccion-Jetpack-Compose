
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        MaterialTheme {
            Saludo(nombre = "Android")
        }
    }
}

@Composable
fun Saludo(nombre: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Hola, $nombre!")
    }
}
