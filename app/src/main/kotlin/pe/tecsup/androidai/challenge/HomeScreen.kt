package pe.tecsup.androidai.challenge

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pe.tecsup.androidai.core.ui.theme.AndroidAITheme

@Composable
fun HomeScreen(days: List<ChallengeDay>, onOpenDay: (Int) -> Unit, modifier: Modifier = Modifier) {
  val done = days.count { it.content != null }
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    item {
      Text("$done de ${days.size} días construidos", style = MaterialTheme.typography.bodyMedium)
    }
    items(days, key = { it.number }) { day ->
      val ready = day.content != null
      Card(
        onClick = { onOpenDay(day.number) },
        enabled = ready,
        modifier = Modifier.fillMaxWidth().alpha(if (ready) 1f else 0.5f),
      ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
          Text(day.label, fontWeight = FontWeight.Bold, modifier = Modifier.width(72.dp))
          Column {
            Text(day.title, style = MaterialTheme.typography.titleMedium)
            Text(day.topics, style = MaterialTheme.typography.bodySmall)
          }
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
  AndroidAITheme { HomeScreen(days = challengeDays.take(4), onOpenDay = {}) }
}
