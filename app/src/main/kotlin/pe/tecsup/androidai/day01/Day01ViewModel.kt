package pe.tecsup.androidai.day01

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.ai.GenerativeModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pe.tecsup.androidai.core.ai.Gemini

/** Todo lo que la pantalla necesita dibujar. */
data class Day01UiState(
  val prompt: String = "Explain what a token is, in one sentence.",
  val isLoading: Boolean = false,
  val promptTokens: Int? = null,
  val reply: String? = null,
  val error: String? = null,
  // "Your part": la misma frase en dos idiomas.
  val englishText: String = "Models don't read words, they read tokens.",
  val otherText: String = "Los modelos no leen palabras, leen tokens.",
  val englishTokens: Int? = null,
  val otherTokens: Int? = null,
  val isCounting: Boolean = false,
)

class Day01ViewModel : ViewModel() {

  // Se crea una sola vez y de forma perezosa: si falta google-services.json,
  // el error aparece en pantalla en vez de cerrar la app.
  private val model: GenerativeModel by lazy {
    Gemini.model()
  }

  private val _uiState = MutableStateFlow(Day01UiState())
  val uiState: StateFlow<Day01UiState> = _uiState.asStateFlow()

  fun onPromptChange(value: String) = _uiState.update { it.copy(prompt = value) }
  fun onEnglishChange(value: String) = _uiState.update { it.copy(englishText = value, englishTokens = null) }
  fun onOtherChange(value: String) = _uiState.update { it.copy(otherText = value, otherTokens = null) }

  /** Cuenta los tokens del prompt y luego pide la respuesta a Gemini. */
  fun send() {
    val prompt = _uiState.value.prompt.trim()
    if (prompt.isEmpty() || _uiState.value.isLoading) return
    _uiState.update { it.copy(isLoading = true, error = null, reply = null, promptTokens = null) }

    viewModelScope.launch {
      try {
        val tokens = model.countTokens(prompt).totalTokens
        _uiState.update { it.copy(promptTokens = tokens) }
        val reply = model.generateContent(prompt).text ?: "(respuesta vacía)"
        _uiState.update { it.copy(reply = reply) }
      } catch (e: Exception) {
        _uiState.update { it.copy(error = e.readable()) }
      } finally {
        _uiState.update { it.copy(isLoading = false) }
      }
    }
  }

  /** Cuenta los tokens de la misma frase en inglés y en otro idioma. */
  fun compareLanguages() {
    val state = _uiState.value
    if (state.isCounting) return
    _uiState.update { it.copy(isCounting = true, error = null) }

    viewModelScope.launch {
      try {
        val en = model.countTokens(state.englishText).totalTokens
        val other = model.countTokens(state.otherText).totalTokens
        _uiState.update { it.copy(englishTokens = en, otherTokens = other) }
      } catch (e: Exception) {
        _uiState.update { it.copy(error = e.readable()) }
      } finally {
        _uiState.update { it.copy(isCounting = false) }
      }
    }
  }

  private fun Exception.readable(): String =
    "${this::class.simpleName}: ${message ?: "error desconocido"}"
}
