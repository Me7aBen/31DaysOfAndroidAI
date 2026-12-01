package pe.tecsup.androidai.challenge

import androidx.compose.runtime.Composable
import pe.tecsup.androidai.day01.Day01Screen

/** Un día del reto. [content] es null mientras el día no esté construido. */
data class ChallengeDay(
  val number: Int,
  val title: String,
  val topics: String,
  val content: (@Composable () -> Unit)? = null,
) {
  val label: String get() = "Day %02d".format(number)
}

/**
 * Registro de los 31 días. Para agregar un día nuevo:
 * 1. Crea el paquete `dayNN/` con su pantalla y ViewModel.
 * 2. Reemplaza su entrada aquí con título, temas y `content = { DayNNScreen() }`.
 */
val challengeDays: List<ChallengeDay> = (1..31).map { n ->
  when (n) {
    1 -> ChallengeDay(1, "Your first AI app", "Tokens · Inference · Context window") { Day01Screen() }
    else -> ChallengeDay(n, "Próximamente", "Se desbloquea el día del reto")
  }
}
