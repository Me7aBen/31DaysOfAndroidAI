package pe.tecsup.androidai.core.ai

import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

/** Punto único para crear modelos de Gemini vía Firebase AI Logic. La API key vive en Firebase. */
object Gemini {
  /** Modelo Flash vigente según la doc de Firebase AI Logic (nov 2026). */
  const val FLASH = "gemini-3.8-flash"

  fun model(name: String = FLASH): GenerativeModel =
    Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(name)
}
