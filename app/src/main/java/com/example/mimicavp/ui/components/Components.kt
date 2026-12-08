package com.example.mimicavp.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Tarjeta de palabra central con animación fade+slide */
@Composable
fun WordCard(word: String, modifier: Modifier = Modifier) {
    AnimatedContent(
        targetState = word,
        transitionSpec = {
            (fadeIn(tween(200)) + slideInVertically { -30 })
                .togetherWith(fadeOut(tween(150)) + slideOutVertically { 30 })
        },
        label = "word_anim",
        modifier = modifier
    ) { target ->
        Text(
            text = target,
            style = MaterialTheme.typography.displayMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 42.sp
            ),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
        )
    }
}

/** Display del temporizador con pulso cuando quedan < 10 s */
@Composable
fun TimerDisplay(seconds: Int, modifier: Modifier = Modifier) {
    val isUrgent = seconds in 1..9

    // Animación de pulso en los últimos 10 segundos
    val scale by if (isUrgent) {
        rememberInfiniteTransition(label = "pulse").animateFloat(
            initialValue = 1f,
            targetValue = 1.15f,
            animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse),
            label = "scale"
        )
    } else {
        // Sin animación: valor fijo
        androidx.compose.runtime.remember { androidx.compose.runtime.mutableFloatStateOf(1f) }
            .let { state ->
                object : androidx.compose.runtime.State<Float> {
                    override val value: Float get() = state.floatValue
                }
            }
    }

    val color = when {
        isUrgent          -> MaterialTheme.colorScheme.error
        seconds in 10..20 -> MaterialTheme.colorScheme.tertiary
        else              -> MaterialTheme.colorScheme.primary
    }

    val minutes  = seconds / 60
    val secs     = seconds % 60
    val timeText = "%02d:%02d".format(minutes, secs)

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .scale(scale)
            .background(color.copy(alpha = 0.12f), CircleShape)
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Text(
            text  = timeText,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color      = color
            )
        )
    }
}

/** Botones "Acierto" y "Pase" grandes en la parte inferior */
@Composable
fun ActionButtons(
    onGotIt: () -> Unit,
    onSkip:  () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier            = modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Botón Pase (rojo)
        FilledTonalButton(
            onClick  = onSkip,
            enabled  = enabled,
            modifier = Modifier.weight(1f).padding(end = 8.dp).size(height = 72.dp, width = 1.dp),
            colors   = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor   = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            shape    = MaterialTheme.shapes.extraLarge
        ) {
            Icon(Icons.Default.Close, contentDescription = "Pase", modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(8.dp))
            Text("Pase", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
        }

        // Botón Acierto (verde/primario)
        Button(
            onClick  = onGotIt,
            enabled  = enabled,
            modifier = Modifier.weight(1f).padding(start = 8.dp).size(height = 72.dp, width = 1.dp),
            colors   = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor   = MaterialTheme.colorScheme.onSecondary
            ),
            shape    = MaterialTheme.shapes.extraLarge
        ) {
            Icon(Icons.Default.Check, contentDescription = "Acierto", modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(8.dp))
            Text("Acierto", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}
