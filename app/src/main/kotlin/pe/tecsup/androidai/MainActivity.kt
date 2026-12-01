package pe.tecsup.androidai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import pe.tecsup.androidai.challenge.HomeScreen
import pe.tecsup.androidai.challenge.challengeDays
import pe.tecsup.androidai.core.ui.theme.AndroidAITheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent { AndroidAITheme { ChallengeApp() } }
  }
}

/** Navegación mínima: la lista de días o el día abierto. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChallengeApp() {
  var openDay by rememberSaveable { mutableStateOf<Int?>(null) }
  val day = challengeDays.firstOrNull { it.number == openDay }

  BackHandler(enabled = day != null) { openDay = null }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text(day?.let { "${it.label} · ${it.title}" } ?: stringResource(R.string.app_name)) },
        navigationIcon = {
          if (day != null) TextButton(onClick = { openDay = null }) { Text("←") }
        },
      )
    },
  ) { padding ->
    Box(Modifier.padding(padding)) {
      val content = day?.content
      if (content != null) content() else HomeScreen(challengeDays, onOpenDay = { openDay = it })
    }
  }
}
