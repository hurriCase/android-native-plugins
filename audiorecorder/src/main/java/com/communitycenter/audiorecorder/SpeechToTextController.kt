package com.communitycenter.audiorecorder

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.annotation.Keep
import java.util.Locale

@Keep
@Suppress("unused")
class SpeechToTextController(private val context: Context) {
    private var speechRecognizer: SpeechRecognizer? = null
    private var recognitionIntent: Intent? = null

    fun init(
        languageCode: String = Locale.getDefault().toLanguageTag(),
        onResult: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)

        recognitionIntent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, languageCode)
        }

        speechRecognizer?.setRecognitionListener(
            SpeechRecognitionListener(onResult, onError)
        )
    }

    fun startListening() {
        recognitionIntent?.let { intent ->
            speechRecognizer?.startListening(intent)
        }
    }

    fun stopListening() {
        speechRecognizer?.stopListening()
    }

    fun destroy() {
        speechRecognizer?.destroy()
        speechRecognizer = null
    }
}
