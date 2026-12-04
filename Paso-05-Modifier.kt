
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        MaterialTheme {
            ConModifier()
        }
    }
}

@Composable
fun ConModifier() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Ejemplo de modificadores",
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Segundo ejemplo",
            modifier = Modifier
                .padding(16.dp)
                .background(Color.LightGray)
                .padding(12.dp)
        )
    }
}
