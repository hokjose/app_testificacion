package com.example.testificacionappmovil.versiculos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testificacionappmovil.navigation.AppRoutes

@Composable
fun VersiculosScreen(navController: NavController) {
    // Campos que el usuario está escribiendo
    val versiculoDia = remember { mutableStateOf("") }
    val impacto = remember { mutableStateOf("") }
    val carrera = remember { mutableStateOf("") }

    // Lo que ya se “guardó”
    val versiculoGuardado = remember { mutableStateOf<String?>(null) }
    val impactoGuardado = remember { mutableStateOf<String?>(null) }
    val carreraGuardada = remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Versículos del día",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        // Tarjeta con un versículo sugerido
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "“Vosotros sois la luz del mundo; una ciudad asentada sobre un monte no se puede esconder.”",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Left
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Mateo 5:14",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Piensa hoy en una persona a la que puedas iluminar con un mensaje de esperanza.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // ---------- FORMULARIO DE ENTRADA ----------
        Text(
            text = "Tu reflexión de hoy",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = versiculoDia.value,
            onValueChange = { versiculoDia.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Mi versículo del día") },
            singleLine = false,
            maxLines = 3
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = impacto.value,
            onValueChange = { impacto.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Qué me impactó más de esto") },
            singleLine = false,
            maxLines = 4
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = carrera.value,
            onValueChange = { carrera.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Mi carrera (por ejemplo: Ingeniería de Sistemas)") },
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        // 👉 GUARDAR / BORRAR SOLO CAMPOS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    versiculoGuardado.value = versiculoDia.value.ifBlank { null }
                    impactoGuardado.value = impacto.value.ifBlank { null }
                    carreraGuardada.value = carrera.value.ifBlank { null }
                }
            ) {
                Text("Guardar reflexión")
            }

            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = {
                    // 👇 Solo limpia lo que estás escribiendo
                    versiculoDia.value = ""
                    impacto.value = ""
                    carrera.value = ""
                }
            ) {
                Text("Borrar campos")
            }
        }

        // ---------- MOSTRAR LO GUARDADO ----------
        if (versiculoGuardado.value != null ||
            impactoGuardado.value != null ||
            carreraGuardada.value != null
        ) {
            Spacer(Modifier.height(20.dp))

            Text(
                text = "Resumen de tu día",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    versiculoGuardado.value?.let {
                        Text(
                            text = "📖 Versículo del día:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(8.dp))
                    }

                    impactoGuardado.value?.let {
                        Text(
                            text = "💡 Lo que más me impactó:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(8.dp))
                    }

                    carreraGuardada.value?.let {
                        Text(
                            text = "🎓 Mi carrera:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { navController.popBackStack() }
        ) {
            Text("Volver al menú principal")
        }

        Spacer(Modifier.height(8.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { navController.navigate(AppRoutes.Chat.route) }
        ) {
            Text("Compartir mi reflexión en el chat de oración")
        }
    }
}