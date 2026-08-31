# PronunciApp — MVP

App Android (Kotlin + Jetpack Compose) para practicar pronunciación de inglés,
pensada para hispanohablantes. Este es el **MVP** (fase 1) acordado:

- ✅ Buscar palabra (diccionario local con 60 palabras iniciales)
- ✅ Significado en español, IPA, pronunciación aproximada para hispanohablantes
- ✅ Audio con voz normal y voz lenta (TTS del sistema)
- ✅ Ejemplo de uso + traducción
- ✅ Favoritos ("Mis palabras")
- ✅ Pantalla de progreso (palabras practicadas, búsquedas, racha diaria, favoritos)
- ✅ Modo claro / oscuro (sigue el tema del sistema)
- ✅ Sin cuentas, sin pagos, sin publicidad
- ✅ Todo funciona 100% offline

Lo que **no** está en este MVP todavía (fase 2, bajo el mismo enfoque):
grabación y puntuación de pronunciación, frases, sonidos difíciles (TH, R, V…),
pares mínimos, flashcards con repetición espaciada, historial, modo diario.
Se agregará sobre esta misma base de código.

---

## ⚠️ Importante: aquí no se genera el APK compilado

Este proyecto se escribió en un entorno sin Android SDK ni acceso a los
repositorios de Google, así que **no pude compilar ni probar el APK yo
mismo**. Por eso incluí un workflow de **GitHub Actions** (ver más abajo)
que compila el APK real en la nube — los servidores de GitHub sí tienen el
Android SDK instalado. Aun así, la instalación real en tu teléfono y las
pruebas de botones, navegación y audio las tienes que hacer tú, o pedírmelo
paso a paso.

## Cómo generar el APK con GitHub Actions (sin instalar nada en tu PC)

1. Crea una cuenta gratuita en [github.com](https://github.com) si no tienes una.
2. Crea un repositorio nuevo (puede ser privado): botón verde **"New"** →
   ponle un nombre, por ejemplo `pronunciapp` → **Create repository**.
3. En la página del repo recién creado, haz clic en **"uploading an existing file"**
   (o "Add file" → "Upload files").
4. Descomprime el `.zip` que te di en tu computadora y arrastra **todo el
   contenido de la carpeta `PronunciApp`** (no la carpeta en sí, su
   contenido: `app/`, `.github/`, `build.gradle.kts`, etc.) a la ventana de
   subida de GitHub. Confirma el commit.
5. Ve a la pestaña **"Actions"** del repositorio. Debería aparecer
   automáticamente un workflow llamado **"Build APK"** ejecutándose (tarda
   unos 3-6 minutos la primera vez).
6. Cuando termine con el ✅ verde, entra a esa ejecución y baja hasta
   **"Artifacts"**. Ahí vas a encontrar `PronunciApp-debug-apk` — descárgalo
   (es un .zip que contiene el `.apk` adentro).
7. Descomprime ese .zip, copia el `.apk` a tu teléfono (por USB, WhatsApp,
   Google Drive, correo, etc.) y ábrelo para instalarlo. Android te pedirá
   activar "Instalar apps de fuentes desconocidas" la primera vez — es
   normal, porque no viene de la Play Store.

Si algo falla en el paso 5 (la ✕ roja en vez de ✅), copia el error del log
y pégamelo aquí — reviso el código y lo corrijo.

## Alternativa: compilarlo tú mismo con Android Studio

1. Instala [Android Studio](https://developer.android.com/studio) (gratis).
2. Abre este proyecto: `File > Open` y selecciona la carpeta `PronunciApp`.
3. Espera a que Android Studio descargue el Gradle Wrapper y las dependencias
   automáticamente (necesita Internet solo para esto, una vez).
4. Conecta tu teléfono Android por USB con "Depuración USB" activada, o usa
   un emulador.
5. Presiona el botón ▶ (Run) para instalar y probar directamente, o ve a
   `Build > Build Bundle(s)/APK(s) > Build APK(s)` para generar el archivo
   `app-debug.apk` en `app/build/outputs/apk/debug/`.

## Estructura del proyecto

```
PronunciApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/pronunciapp/app/
│   │   │   ├── MainActivity.kt
│   │   │   ├── data/            # Repositorio + Room (base de datos local)
│   │   │   ├── tts/             # Wrapper de TextToSpeech
│   │   │   ├── viewmodel/       # ViewModels (MVVM)
│   │   │   ├── ui/screens/      # Pantallas Compose
│   │   │   ├── ui/theme/        # Colores y tema claro/oscuro
│   │   │   └── navigation/      # Navegación entre pantallas
│   │   ├── assets/words.json    # Diccionario offline (60 palabras)
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Dependencias utilizadas (todas gratuitas y de código abierto)

| Librería | Uso |
|---|---|
| Jetpack Compose + Material 3 | Interfaz de usuario |
| Navigation Compose | Navegación entre pantallas |
| Room | Base de datos local (SQLite) |
| Kotlin Coroutines / Flow | Programación asíncrona y estado reactivo |
| `android.speech.tts.TextToSpeech` (framework de Android, no es librería externa) | Audio de pronunciación |
| `org.json` | Lectura del diccionario `words.json` |
| `desugar_jdk_libs` | Permite usar `java.time` en Android antiguo (API 24+) |

No se usa ninguna API de pago, ninguna librería con licencia restrictiva, ni
código copiado de otra app.

## Qué funciona offline y qué no

- **100% offline:** búsqueda de palabras, IPA, pronunciación aproximada,
  significado, ejemplos, favoritos, progreso, modo claro/oscuro. Todo se
  guarda en una base de datos Room local en el teléfono.
- **Audio (TTS):** offline si el teléfono ya tiene instalado el paquete de
  voz en inglés (Ajustes ▸ Accesibilidad ▸ Salida de texto a voz ▸ motor de
  Google ▸ Instalar datos de voz — es gratis y se hace una sola vez). Si no
  lo tiene instalado, Android puede pedir descargarlo; eso lo gestiona el
  sistema operativo, no esta app, y la app avisa con un mensaje si el motor
  de voz no está disponible.
- **Nada se envía a servidores externos.** La app no pide permiso de
  Internet en el `AndroidManifest.xml`.

## Privacidad

Este MVP no graba audio del usuario todavía (esa función llega en la fase 2,
la comparación de pronunciación). Cuando se implemente, no se enviará
ninguna grabación a servidores externos sin tu autorización explícita, y se
explicará claramente qué datos se procesan y dónde.

## Próximos pasos sugeridos (fase 2)

1. Grabación de voz + comparación básica de pronunciación (puntuación).
2. Sección de sonidos difíciles (TH, R, V, B, SH, CH, J, Z, vocales).
3. Pares mínimos (ship/sheep, live/leave, etc.).
4. Práctica de frases.
5. Flashcards con repetición espaciada.
6. Historial y "Práctica de hoy".

Dime cuándo quieres que continúe con la fase 2 y seguimos sobre esta misma
base de código.
