package com.example.klexifrontend.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.klexifrontend.components.*
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors

@Composable
fun TherapistDashboardScreen(stateManager: AppStateManager) {
    var showAddNoteDialog by remember { mutableStateOf(false) }
    var noteText by remember { mutableStateOf("") }
    var noteArea by remember { mutableStateOf("Lectura") }
    var selectedStudent by remember { mutableStateOf("Galilea Tamayo") }

    PlatformBackground(showBottomGround = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = { stateManager.cerrarSesionSegura() },
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Text("←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Panel Terapeuta",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KlexiColors.TextDark
                    )
                    Text(
                        text = "Dr. Cesar",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.PurplePrimary
                    )
                }

                Button(
                    onClick = { stateManager.logout() },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                    modifier = Modifier.height(40.dp)
                ) {
                    Text("Cerrar Sesión 🚪", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Therapist Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .weight(1f)
                    .shadow(10.dp, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Active Patient Header Card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = KlexiColors.CardBackground
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Alumno en Seguimiento:", fontSize = 12.sp, color = KlexiColors.TextMuted)
                                Text(
                                    text = "Galilea Tamayo",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = KlexiColors.TextDark
                                )
                                Text(
                                    text = "Tutor responsable: Alejandro Lopez",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = KlexiColors.PurplePrimary
                                )
                            }
                            StarPointsBadge(level = 1, points = 120)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Progress Donut & Skill Areas
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Avance de Galilea", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            Spacer(modifier = Modifier.height(10.dp))
                            DonutProgressChart(percentage = 78, size = 110.dp)
                        }

                        Column {
                            Text("Áreas Evaluadas", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            Spacer(modifier = Modifier.height(8.dp))
                            LegendItem(color = Color(0xFF22C55E), label = "Lectura (85%)")
                            LegendItem(color = Color(0xFFA855F7), label = "Escritura (70%)")
                            LegendItem(color = Color(0xFFFB923C), label = "Comprensión (75%)")
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Monthly Evolution Bar Chart
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = KlexiColors.CardBackground
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Evolución Mensual del Desempeño", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            Spacer(modifier = Modifier.height(8.dp))
                            SimpleBarChart(data = listOf(35f, 45f, 60f, 70f, 78f, 85f), barColor = KlexiColors.PurplePrimary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Últimos 6 meses de sesiones", fontSize = 11.sp, color = KlexiColors.TextMuted)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Action Button: Zona de Comentarios
                    KlexiButton(
                        text = "Publicar Observaciones al Tutor  📝",
                        onClick = { showAddNoteDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Reportes de Fallos y Dificultades Detectadas en Tiempo Real
                    Text(
                        text = "⚠️ Reportes de Fallos en Juegos (Alertas del Alumno)",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626),
                        modifier = Modifier.align(Alignment.Start)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    if (stateManager.studentFailureReports.isEmpty()) {
                        Text(
                            "No se han registrado fallos recientes.",
                            fontSize = 13.sp,
                            color = KlexiColors.TextMuted,
                            modifier = Modifier.align(Alignment.Start)
                        )
                    } else {
                        stateManager.studentFailureReports.forEach { report ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFFEF2F2)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Alumno: ${report.studentName}",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = KlexiColors.TextDark
                                        )
                                        Text(report.timestamp, fontSize = 11.sp, color = KlexiColors.TextMuted)
                                    }
                                    Text(
                                        text = "Tutor responsable: ${report.tutorName} (${report.ageRange})",
                                        fontSize = 12.sp,
                                        color = KlexiColors.TextMuted
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "Ejercicio: ${report.gameTitle}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = KlexiColors.PurplePrimary
                                    )
                                    Text(
                                        text = "Respuesta seleccionada: '${report.selectedAnswer}' (Incorrecta) | Correcta: '${report.correctAnswer}'",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFFB91C1C)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    OutlinedButton(
                                        onClick = {
                                            noteText = "Se observó dificultad en el ejercicio '${report.gameTitle}'. Seleccionó '${report.selectedAnswer}' en lugar de '${report.correctAnswer}'. Se sugiere reforzar ${report.area}."
                                            noteArea = report.area
                                            showAddNoteDialog = true
                                        },
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.height(36.dp)
                                    ) {
                                        Text("Redactar nota para el tutor 📝", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Section Title
                    Text(
                        text = "Observaciones Enviadas a Alejandro Lopez y Galilea",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.TextDark,
                        modifier = Modifier.align(Alignment.Start)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    stateManager.therapistNotes.forEach { note ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            shape = RoundedCornerShape(16.dp),
                            color = KlexiColors.CardBackground
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = KlexiColors.PurpleLight
                                    ) {
                                        Text(
                                            text = note.area,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = KlexiColors.PurplePrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                    Text(note.date, fontSize = 11.sp, color = KlexiColors.TextMuted)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(note.text, fontSize = 14.sp, color = KlexiColors.TextDark)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "✓ Visible para: Alejandro Lopez (Tutor) y Galilea Tamayo",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF16A34A)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Add Notes / Observation Dialog
        if (showAddNoteDialog) {
            Dialog(onDismissRequest = { showAddNoteDialog = false }) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .shadow(12.dp, RoundedCornerShape(28.dp)),
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Zona de Comentarios y Observaciones",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = KlexiColors.TextDark,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        Text(
                            text = "Terapeuta: Dr. Cesar",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.PurplePrimary
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Category Selector
                        Text(
                            text = "Selecciona el área:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.TextDark,
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("Lectura", "Escritura", "Comprensión").forEach { area ->
                                val isSel = noteArea == area
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp)
                                        .border(
                                            1.dp,
                                            if (isSel) KlexiColors.PurplePrimary else KlexiColors.CardBorder,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { noteArea = area },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSel) KlexiColors.PurpleLight else Color.White
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = area,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSel) KlexiColors.PurplePrimary else KlexiColors.TextDark
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = noteText,
                            onValueChange = { noteText = it },
                            label = { Text("Escribe las observaciones para Alejandro (Padre) y Galilea...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            shape = RoundedCornerShape(16.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            OutlinedButton(
                                onClick = { showAddNoteDialog = false },
                                shape = RoundedCornerShape(20.dp)
                            ) {
                                Text("Cancelar")
                            }

                            KlexiButton(
                                text = "Enviar  💬",
                                onClick = {
                                    stateManager.addTherapistNote(
                                        text = noteText,
                                        area = noteArea,
                                        studentName = selectedStudent
                                    )
                                    noteText = ""
                                    showAddNoteDialog = false
                                },
                                modifier = Modifier.width(130.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
