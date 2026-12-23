package com.example.kidsapp.utils

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import com.google.mlkit.nl.translate.Translator

object TranslatorUtil {
    private val translators = mutableMapOf<String, Translator>()

    fun translate(
        text: String,
        targetLang: String,
        onResult: (String) -> Unit
    ) {
        if (targetLang == "English" || text.isBlank()) {
            onResult(text)
            return
        }

        val targetCode = when (targetLang) {
            "Tamil" -> TranslateLanguage.TAMIL
            "Hindi" -> TranslateLanguage.HINDI
            else -> TranslateLanguage.ENGLISH
        }

        if (targetCode == TranslateLanguage.ENGLISH) {
            onResult(text)
            return
        }

        val key = "${TranslateLanguage.ENGLISH}_$targetCode"
        val translator = translators.getOrPut(key) {
            val options = TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.ENGLISH)
                .setTargetLanguage(targetCode)
                .build()
            Translation.getClient(options)
        }
        
        val conditions = DownloadConditions.Builder().build()
        translator.downloadModelIfNeeded(conditions)
            .addOnSuccessListener {
                translator.translate(text)
                    .addOnSuccessListener { translatedText ->
                        onResult(translatedText)
                    }
                    .addOnFailureListener {
                        onResult(text) // fallback
                    }
            }
            .addOnFailureListener {
                onResult(text) // fallback
            }
    }
}