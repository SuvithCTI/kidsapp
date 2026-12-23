package com.example.kidsapp.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import com.example.kidsapp.UserProfile
import com.example.kidsapp.utils.TranslatorUtil

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontWeight: FontWeight? = null,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true
) {
    var translatedText by remember(text, UserProfile.language.value) { mutableStateOf(text) }

    LaunchedEffect(text, UserProfile.language.value) {
        if (UserProfile.language.value == "English") {
            translatedText = text
        } else {
            TranslatorUtil.translate(text, UserProfile.language.value) { result ->
                translatedText = result
            }
        }
    }

    Text(
        text = translatedText,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
        softWrap = softWrap
    )
}
