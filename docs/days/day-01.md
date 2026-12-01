# Day 01 · Your first AI app

**Fecha:** martes 1 de diciembre · **Temas:** tokens · inferencia · ventana de contexto

## Lo que aprendí

- **Token:** el modelo no lee palabras, lee pedazos de texto. En inglés, unos 4 caracteres por token.
- **Inferencia:** el modelo predice el siguiente token, lo agrega al texto y repite hasta terminar. Por eso la respuesta llega por partes y las respuestas largas tardan más.
- **Ventana de contexto:** el prompt y la respuesta juntos deben caber en ella; se mide en tokens. También pagas por token, así que conviene saber cuántos envías.

## Lo que construí

- Código: `app/src/main/kotlin/pe/tecsup/androidai/day01/`
- Una pantalla con prompt, botón **Send** y la respuesta de Gemini (`gemini-3.8-flash` vía Firebase AI Logic).
- Antes de enviar, `countTokens()` cuenta los tokens del prompt y el número aparece junto a la respuesta.
- `Day01ViewModel` expone el estado con `StateFlow`, muestra un indicador de carga y convierte los errores en texto.
- Una sección que cuenta los tokens de la misma frase en inglés y en español.

## Mi parte

| Frase | Tokens |
|---|---|
| Models don't read words, they read tokens. | __ |
| Los modelos no leen palabras, leen tokens. | __ |

Diferencia: __ tokens (__ %). Se retoma el Day 25, cuando se vea el costo.

## Listo cuando

- [ ] Escribo un prompt y la respuesta de Gemini aparece en pantalla.
- [ ] Se muestra el conteo de tokens del prompt.
- [ ] Tengo mis números de inglés vs español.

## Post

```
Day 1 of #31DaysOfAndroidAI is done.

Today I made my first Gemini call from an Android app, and learned that models don't read words, they read tokens.

Fun fact: the same sentence took __ tokens in English and __ tokens in Spanish.

Building along with Android Engineers.

https://www.androidengineers.in/31-days-android-ai?utm_source=share&utm_medium=challenge&utm_content=day01#day-1
```

- [ ] Publicado con captura o grabación de la app (link: )
- [ ] Enviado en el [formulario del certificado](https://docs.google.com/forms/d/e/1FAIpQLSddQuyEuhsalJUQOToCRqaJiMS7nRdZVZvuCuTrhd5wGFBhZw/viewform?usp=pp_url&entry.1059907360=Day%201) (dentro de 48 h)
