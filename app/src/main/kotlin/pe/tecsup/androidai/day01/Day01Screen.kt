package pe.tecsup.androidai.day01

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.tecsup.androidai.core.ui.theme.AndroidAITheme

@Composable
fun Day01Screen(viewModel: Day01ViewModel = viewModel()) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  Day01Content(
    state = state,
    onPromptChange = viewModel::onPromptChange,
    onSend = viewModel::send,
    onEnglishChange = viewModel::onEnglishChange,
    onOtherChange = viewModel::onOtherChange,
    onCompare = viewModel::compareLanguages,
  )
}

@Composable
fun Day01Content(
  state: Day01UiState,
  onPromptChange: (String) -> Unit,
  onSend: () -> Unit,
  onEnglishChange: (String) -> Unit,
  onOtherChange: (String) -> Unit,
  onCompare: () -> Unit,
) {
  Column(
    modifier = Modifier
      .fillMaxSize()
      .imePadding()
      .verticalScroll(rememberScrollState())
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    OutlinedTextField(
      value = state.prompt,
      onValueChange = onPromptChange,
      label = { Text("Prompt") },
      modifier = Modifier.fillMaxWidth(),
      minLines = 2,
    )
    Button(onClick = onSend, enabled = !state.isLoading, modifier = Modifier.fillMaxWidth()) {
      Text(if (state.isLoading) "Pensando…" else "Send")
    }

    if (state.isLoading) {
      Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
        Text("Esperando a Gemini…")
      }
    }

    state.error?.let {
      Text(it, color = MaterialTheme.colorScheme.error)
    }

    if (state.promptTokens != null || state.reply != null) {
      Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          state.promptTokens?.let { AssistChip(onClick = {}, label = { Text("$it tokens en tu prompt") }) }
          state.reply?.let { Text(it) }
        }
      }
    }

    HorizontalDivider(Modifier.padding(vertical = 8.dp))

    Text("Tu parte: la misma frase, dos idiomas", style = MaterialTheme.typography.titleMedium)
    OutlinedTextField(
      value = state.englishText,
      onValueChange = onEnglishChange,
      label = { Text("English") },
      modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
      value = state.otherText,
      onValueChange = onOtherChange,
      label = { Text("Español (u otro idioma)") },
      modifier = Modifier.fillMaxWidth(),
    )
    OutlinedButton(onClick = onCompare, enabled = !state.isCounting, modifier = Modifier.fillMaxWidth()) {
      Text(if (state.isCounting) "Contando…" else "Contar tokens")
    }

    val en = state.englishTokens
    val other = state.otherTokens
    if (en != null && other != null) {
      val diff = other - en
      val pct = if (en > 0) diff * 100 / en else 0
      Text("English: $en tokens · Otro idioma: $other tokens", fontWeight = FontWeight.SemiBold)
      Text(
        when {
          diff > 0 -> "El otro idioma usa $diff tokens más (+$pct%)."
          diff < 0 -> "El otro idioma usa ${-diff} tokens menos ($pct%)."
          else -> "Ambos usan la misma cantidad de tokens."
        },
      )
    }
  }
}

@Preview(showBackground = true)
@Composable
private fun Day01ContentPreview() {
  AndroidAITheme {
    Day01Content(
      state = Day01UiState(promptTokens = 10, reply = "A token is a small piece of text a model reads.", englishTokens = 9, otherTokens = 12),
      onPromptChange = {}, onSend = {}, onEnglishChange = {}, onOtherChange = {}, onCompare = {},
    )
  }
}
