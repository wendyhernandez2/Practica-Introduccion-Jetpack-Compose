
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        MaterialTheme {
            Contador()
        }
    }
}

@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Has pulsado $cuenta veces",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { cuenta++ }) {
            Text("Pulsar")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { cuenta = 0 }) {
            Text("Reiniciar")
        }
    }
}
