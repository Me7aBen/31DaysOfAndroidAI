# Convención de commits

Uso [Conventional Commits](https://www.conventionalcommits.org/es/v1.0.0/):

```
<tipo>(<alcance>): <resumen en imperativo, minúsculas, sin punto final>

<cuerpo opcional: qué cambia y por qué>
```

| Tipo | Para qué |
|---|---|
| `feat` | Funcionalidad nueva (una pantalla, una llamada a Gemini) |
| `fix` | Corrección de un error |
| `refactor` | Cambio de código que no altera el comportamiento |
| `build` | Gradle, dependencias, plugins |
| `docs` | README, apuntes de cada día |
| `test` | Pruebas |
| `chore` | Mantenimiento que no entra en los demás |

**Alcances:** `dayNN` (por ejemplo `day02`), `core`, `challenge`, `app`.

Ejemplos:

```
feat(day02): stream Gemini replies token by token
docs(day02): add notes and token numbers
build: bump Firebase BoM to 35.3.0
```

Para tener la plantilla al escribir commits:

```bash
git config commit.template .gitmessage
```
