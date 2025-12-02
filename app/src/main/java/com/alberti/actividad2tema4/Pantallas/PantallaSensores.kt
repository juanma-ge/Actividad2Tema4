package com.alberti.actividad2tema4.Pantallas

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PantallaSensores(context: Context) {
    var accValues by remember { mutableStateOf("Leyendo...") }
    var gyroValues by remember { mutableStateOf("Leyendo...") }
    var lightValue by remember { mutableStateOf("Leyendo...") }

    DisposableEffect(Unit) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    when (it.sensor.type) {
                        Sensor.TYPE_ACCELEROMETER -> accValues = "X: ${it.values[0].format(2)}\nY: ${it.values[1].format(2)}\nZ: ${it.values[2].format(2)}"
                        Sensor.TYPE_GYROSCOPE -> gyroValues = "X: ${it.values[0].format(2)}\nY: ${it.values[1].format(2)}\nZ: ${it.values[2].format(2)}"
                        Sensor.TYPE_LIGHT -> lightValue = "${it.values[0]} lux"
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        val acc = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val gyro = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val light = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        sensorManager.registerListener(listener, acc, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(listener, gyro, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(listener, light, SensorManager.SENSOR_DELAY_UI)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Sensores en Tiempo Real", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        SensorCard("Acelerómetro", accValues)
        SensorCard("Giroscopio", gyroValues)
        SensorCard("Luz Ambiental", lightValue)
    }
}

@Composable
fun SensorCard(titulo: String, valor: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(valor, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

fun Float.format(digits: Int) = "%.${digits}f".format(this)