# 🎭 MimicaVP

Juego de mímica y charadas para Android, diseñado con **Jetpack Compose + Material Design 3** para jugar en grupo con un solo teléfono.

## Novedades

- **Build actual:** orientación horizontal (landscape), con tarjetas de palabra que cambian de fondo de color en cada palabra.

- **Pantalla horizontal (landscape)** bloqueada para una experiencia cómoda al compartir el teléfono.
- **Fondo de color diferente por palabra:** cada tarjeta recibe un color vibrante aleatorio al aparecer la nueva palabra; animación de entrada, contraste blanco y tarjeta Material 3.
- **18 categorías y cientos de palabras**: Películas, Música, Cultura, Países y lugares, Comidas, Venezuela, Animales, Deportes, Oficios y profesiones, Cosas cotidianas, Videojuegos, Superhéroes y personajes, Objetos, Naturaleza y clima, Memes y situaciones virales, Fiesta y tragos (modo social), Retos de actuación y Humor absurdo.
- Partidas de 2 a 6 jugadores, nombres configurables, turnos, temporizador de 60/90/120 segundos, aciertos/pases y ranking final.
- Selección múltiple de categorías, validación de nombres vacíos o duplicados y preferencias guardadas.
- UI Material 3, superficies y tarjetas redondeadas, botones grandes, tema claro/oscuro del sistema.

## Cómo jugar

1. Configura de 2 a 6 jugadores.
2. Elige una o más categorías y el tiempo por turno.
3. Pasa el teléfono a quien actúa y toca **Empezar ronda**.
4. Actúa la palabra sin decirla. El grupo adivina.
5. Pulsa **Acierto** para sumar o **Pase** para saltar.
6. Al acabarse el tiempo, pasa al siguiente jugador; al final aparece el ranking.

## Fiesta y tragos (modo social)

Es una categoría de humor y mímica de ambiente de fiesta: incluye brindis, cócteles, karaoke, baile, situaciones sociales y escenas absurdas. No exige beber ni propone retos de consumo.

## Build local

Requisitos: Android Studio/Gradle compatible con el proyecto y JDK 17.

```bash
chmod +x gradlew
./gradlew assembleDebug
```

El APK debug se genera en `app/build/outputs/apk/debug/app-debug.apk`.

## GitHub Actions

El workflow **Build APK** se ejecuta con cada push a `main` y también manualmente desde Actions. Compila y publica el APK debug como artefacto durante 30 días.

## Capturas de pantalla

Pantallas a documentar: **Inicio**, **Preparar partida** (jugadores y categorías), **Ronda** (palabra con fondo de color aleatorio, contador y botones) y **Ranking**.

Para añadir capturas reales del dispositivo, guarda imágenes en `docs/screenshots/` como `home.png`, `config.png`, `game.png` y `ranking.png`. No incluimos mockups como si fueran capturas reales: deben tomarse de la app instalada para representar fielmente la compilación.

## Stack

Kotlin · Jetpack Compose · Material 3 · DataStore Preferences · Android Gradle · GitHub Actions
