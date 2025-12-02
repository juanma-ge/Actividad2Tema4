package com.alberti.actividad2tema4

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun ItemTienda(tienda: Tienda, context: Context) {
    var modoDetalle by remember { mutableStateOf(false) }

    val transition = updateTransition(targetState = modoDetalle, label = "transicionDetalle")
    val elevacion by transition.animateDp(label = "elevacion") { if (it) 16.dp else 4.dp }
    val escala by transition.animateFloat(label = "escala") { if (it) 1.05f else 1f }
    val colorSombra by transition.animateColor(label = "color") { if (it) Color.Red else Color.Gray }

    val infiniteTransition = rememberInfiniteTransition(label = "oferta")
    val alphaOferta by if (tienda.oferta) {
        infiniteTransition.animateFloat(
            initialValue = 0.3f, targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000), repeatMode = RepeatMode.Reverse
            ), label = "alpha"
        )
    } else { remember { mutableStateOf(0f) } }

    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()

    Card(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxWidth()
            .offset { IntOffset(offsetX.value.roundToInt(), 0) }
            .graphicsLayer {
                scaleX = escala
                scaleY = escala
                spotShadowColor = colorSombra
            }
            .draggable(
                orientation = Orientation.Horizontal,
                state = rememberDraggableState { delta ->
                    scope.launch {
                        offsetX.snapTo(offsetX.value + delta)
                    }
                },
                onDragStopped = {
                    scope.launch {
                        if (offsetX.value > 150) {
                            try {
                                MediaPlayer.create(context, R.raw.caja).start()
                            } catch (e: Exception) { e.printStackTrace() }
                        }
                        else if (offsetX.value < -150) {
                            try {
                                MediaPlayer.create(context, R.raw.explosion).start()
                            } catch (e: Exception) { e.printStackTrace() }
                        }

                        offsetX.animateTo(
                            targetValue = 0f,
                            animationSpec = spring(dampingRatio = Spring.DampingRatioHighBouncy)
                        )
                    }
                }
            )
            .border(
                width = if (tienda.oferta) 3.dp else 0.dp,
                color = if (tienda.oferta) Color.Red.copy(alpha = alphaOferta) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = elevacion)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = tienda.foto,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(text = tienda.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(text = tienda.calle, style = MaterialTheme.typography.bodyMedium)
                    Text(text = tienda.productoPrincipal, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    if (tienda.oferta) {
                        Text("¡OFERTA ACTIVA!", color = Color.Red, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { modoDetalle = !modoDetalle },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(if (modoDetalle) "Menos info" else "Más info")
            }

            AnimatedVisibility(
                visible = modoDetalle,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Text(
                    text = tienda.descripcion,
                    modifier = Modifier.padding(top = 8.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}