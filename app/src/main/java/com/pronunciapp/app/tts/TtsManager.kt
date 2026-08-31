package com.pronunciapp.app.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

/**
 * Envuelve android.speech.tts.TextToSpeech.
 *
 * Funciona completamente OFFLINE si el usuario tiene instalado el paquete
 * de voz en inglés (US) en su teléfono (Ajustes > Accesibilidad > Salida
 * de texto a voz > motor de Google > Instalar datos de voz).
 * Si no lo tiene, Android puede pedir descargarlo (eso sí requiere Internet
 * una sola vez, lo gestiona el propio sistema operativo, no esta app).
 */
class TtsManager(context: Context) {

    private var isReady = false
    private var pendingUtterance: (() -> Unit)? = null

    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        isReady = status == TextToSpeech.SUCCESS
        if (isReady) {
            tts()?.language = Locale.US
            pendingUtterance?.invoke()
            pendingUtterance = null
        }
    }

    private fun tts(): TextToSpeech? = tts

    fun isEngineReady(): Boolean = isReady

    /** Reproduce el texto. rate = 1.0f normal, 0.5f lento. */
    fun speak(text: String, rate: Float = 1.0f, onDone: (() -> Unit)? = null) {
        val action = {
            tts.setSpeechRate(rate)
            tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    onDone?.invoke()
                }
                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {}
            })
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pronunciapp_utterance")
        }
        if (isReady) action() else pendingUtterance = action
    }

    fun shutdown() {
        tts.stop()
        tts.shutdown()
    }
}
