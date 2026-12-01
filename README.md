# 31 Days of Android AI

Mi recorrido por el reto [#31DaysOfAndroidAI](https://www.androidengineers.in/31-days-android-ai): un día, una pieza de IA en una app Android con Kotlin, Jetpack Compose y Firebase AI Logic (Gemini).

Una sola app: la pantalla de inicio lista los 31 días y cada día construido se abre desde ahí.

## Progreso

| Día | Tema | Estado | Notas |
|---|---|---|---|
| 01 | Your first AI app · tokens, inferencia, ventana de contexto | ✅ | [day-01](docs/days/day-01.md) |
| 02 | | ⏳ | |
| 03 | | ⏳ | |
| 04 | | ⏳ | |
| 05 | | ⏳ | |
| 06 | | ⏳ | |
| 07 | | ⏳ | |
| 08 | | ⏳ | |
| 09 | | ⏳ | |
| 10 | | ⏳ | |
| 11 | | ⏳ | |
| 12 | | ⏳ | |
| 13 | | ⏳ | |
| 14 | | ⏳ | |
| 15 | | ⏳ | |
| 16 | | ⏳ | |
| 17 | | ⏳ | |
| 18 | | ⏳ | |
| 19 | | ⏳ | |
| 20 | | ⏳ | |
| 21 | | ⏳ | |
| 22 | | ⏳ | |
| 23 | | ⏳ | |
| 24 | | ⏳ | |
| 25 | | ⏳ | |
| 26 | | ⏳ | |
| 27 | | ⏳ | |
| 28 | | ⏳ | |
| 29 | | ⏳ | |
| 30 | | ⏳ | |
| 31 | | ⏳ | |

## Estructura

```
app/src/main/kotlin/pe/tecsup/androidai/
├── MainActivity.kt          # Scaffold + navegación: lista de días ↔ día abierto
├── challenge/
│   ├── ChallengeDays.kt     # Registro de los 31 días (título, temas, pantalla)
│   └── HomeScreen.kt        # Lista de días
├── core/
│   ├── ai/Gemini.kt         # Crea modelos de Gemini vía Firebase AI Logic
│   └── ui/theme/            # Tema Material 3
└── day01/                   # Un paquete por día: pantalla + ViewModel
docs/days/                   # Apuntes de cada día (aprendizaje, mi parte, post)
```

## Primer arranque: conectar Firebase

1. En la [consola de Firebase](https://console.firebase.google.com/) crea un proyecto.
2. Agrega una app Android con el package **`pe.tecsup.androidai`** y descarga `google-services.json` en `app/`.
   Está en `.gitignore`: no se sube al repo.
3. Abre **AI Logic** → **Get started** → **Gemini Developer API**. La API key se queda en Firebase, nunca en la app.
4. Ejecuta desde Android Studio, o:
   ```bash
   ./gradlew installDebug
   ```

Sin `google-services.json` el proyecto igual compila; la app muestra el error de Firebase como texto en vez de cerrarse.

## Cómo agrego un día

1. Copia [`docs/days/_template.md`](docs/days/_template.md) a `docs/days/day-NN.md`.
2. Crea `app/src/main/kotlin/pe/tecsup/androidai/dayNN/` con `DayNNScreen.kt` y `DayNNViewModel.kt`.
3. Registra el día en `challenge/ChallengeDays.kt` con su título, temas y `content = { DayNNScreen() }`.
4. Marca ✅ en la tabla de arriba.
5. Haz commits siguiendo [CONTRIBUTING.md](CONTRIBUTING.md), por ejemplo `feat(day02): …`.
