package com.example.klexifrontend.screens

import androidx.compose.foundation.BorderStroke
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
fun TutorDashboardScreen(stateManager: AppStateManager) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Resumen, 1: Observaciones, 2: Recomendaciones
    var showTutorNotifModal by remember { mutableStateOf(false) }

    val tutorName = stateManager.currentUser.tutorFullName ?: "Alejandro Lopez"
    val studentName = if (stateManager.currentUser.fullName.isNotBlank()) stateManager.currentUser.fullName else "Galilea Tamayo"

    PlatformBackground(showBottomGround = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Top Bar with Notification Bell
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

                Text(
                    text = "Perfil de Tutor",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = KlexiColors.TextDark
                )

                // Notification Bell & Logout Button for Tutor
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.clickable { showTutorNotifModal = true }) {
                        IconButton(
                            onClick = { showTutorNotifModal = true },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .shadow(2.dp, CircleShape)
                        ) {
                            Text("🔔", fontSize = 20.sp)
                        }
                        if (stateManager.tutorNotifications.isNotEmpty()) {
                            Badge(
                                modifier = Modifier.align(Alignment.TopEnd),
                                containerColor = Color(0xFFEF4444)
                            ) {
                                Text("${stateManager.tutorNotifications.size}", color = Color.White, fontSize = 9.sp)
                            }
                        }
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
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Card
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
                    // Tutor Avatar & Name
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(KlexiColors.PurpleLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👨‍👩‍👧", fontSize = 36.sp)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = tutorName,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = KlexiColors.TextDark
                            )
                            Text(
                                text = "Tutor de $studentName",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = KlexiColors.PurplePrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // 3 Tabs (Resumen, Observaciones, Recomendaciones)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(KlexiColors.PurpleLight, RoundedCornerShape(20.dp))
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TabButton("Resumen", selectedTab == 0, modifier = Modifier.weight(1f)) { selectedTab = 0 }
                        TabButton("Observaciones", selectedTab == 1, modifier = Modifier.weight(1f)) { selectedTab = 1 }
                        TabButton("Recomendaciones", selectedTab == 2, modifier = Modifier.weight(1f)) { selectedTab = 2 }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Tab Content
                    when (selectedTab) {
                        0 -> {
                            // Resumen Content
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Surface(
                                    modifier = Modifier
                                        .weight(1.2f)
                                        .border(1.5.dp, KlexiColors.CardBorder, RoundedCornerShape(20.dp)),
                                    shape = RoundedCornerShape(20.dp),
                                    color = KlexiColors.CardBackground
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text("Avance general", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                        Spacer(modifier = Modifier.height(10.dp))
                                        SimpleBarChart(data = listOf(35f, 45f, 60f, 70f, 78f, 85f))
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text("Últimos 6 meses de $studentName", fontSize = 11.sp, color = KlexiColors.TextMuted)
                                    }
                                }

                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .border(1.5.dp, KlexiColors.CardBorder, RoundedCornerShape(20.dp)),
                                    shape = RoundedCornerShape(20.dp),
                                    color = KlexiColors.CardBackground
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text("Áreas a reforzar", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                        Spacer(modifier = Modifier.height(10.dp))
                                        LegendItem(color = Color(0xFF22C55E), label = "Lectura (85%)")
                                        LegendItem(color = Color(0xFFA855F7), label = "Escritura (70%)")
                                        LegendItem(color = Color(0xFFFB923C), label = "Comprensión (75%)")
                                    }
                                }
                            }
                        }

                        1 -> {
                            // Observaciones Content (Notas y comentarios en tiempo real del Dr. Cesar)
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Observaciones y Comentarios del Dr. Cesar", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = KlexiColors.PurpleLight
                                    ) {
                                        Text(
                                            text = "Terapeuta: Dr. Cesar",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = KlexiColors.PurplePrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // Banner destacado si hay notificaciones recientes del terapeuta
                                if (stateManager.tutorNotifications.isNotEmpty()) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(16.dp),
                                        color = Color(0xFFFEF3C7),
                                        border = BorderStroke(1.5.dp, Color(0xFFF59E0B))
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("📢", fontSize = 26.sp)
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Column {
                                                Text("¡Nuevo comentario del Dr. Cesar!", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF92400E))
                                                Text("Tienes ${stateManager.tutorNotifications.size} aviso(s) directo(s) del terapeuta en tu perfil.", fontSize = 12.sp, color = Color(0xFFB45309))
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(14.dp))
                                }

                                if (stateManager.therapistNotes.isEmpty() && stateManager.tutorNotifications.isEmpty()) {
                                    Text(
                                        "No hay observaciones registradas aún.",
                                        fontSize = 14.sp,
                                        color = KlexiColors.TextMuted
                                    )
                                } else {
                                    // Mostrar Notas del Terapeuta
                                    stateManager.therapistNotes.forEach { note ->
                                        Surface(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 6.dp),
                                            shape = RoundedCornerShape(16.dp),
                                            color = KlexiColors.CardBackground,
                                            border = BorderStroke(1.dp, KlexiColors.CardBorder)
                                        ) {
                                            Row(modifier = Modifier.padding(14.dp)) {
                                                Text("💬 ", fontSize = 16.sp)
                                                Column {
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.SpaceBetween
                                                    ) {
                                                        Text(
                                                            text = "Área: ${note.area} (Dr. Cesar)",
                                                            fontSize = 13.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = KlexiColors.PurplePrimary
                                                        )
                                                        Text(note.date, fontSize = 11.sp, color = KlexiColors.TextMuted)
                                                    }
                                                    Spacer(modifier = Modifier.height(4.dp))
                                                    Text(note.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = KlexiColors.TextDark)
                                                }
                                            }
                                        }
                                    }

                                    // Mostrar Notificaciones del Tutor de parte del Terapeuta
                                    stateManager.tutorNotifications.forEach { notif ->
                                        Surface(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 6.dp),
                                            shape = RoundedCornerShape(16.dp),
                                            color = Color(0xFFEFF6FF),
                                            border = BorderStroke(1.dp, Color(0xFF3B82F6))
                                        ) {
                                            Row(modifier = Modifier.padding(14.dp)) {
                                                Text("🔔 ", fontSize = 16.sp)
                                                Column {
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.SpaceBetween
                                                    ) {
                                                        Text(
                                                            text = notif.title,
                                                            fontSize = 13.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = Color(0xFF1D4ED8)
                                                        )
                                                        Text(notif.timestamp, fontSize = 11.sp, color = KlexiColors.TextMuted)
                                                    }
                                                    Spacer(modifier = Modifier.height(4.dp))
                                                    Text(notif.message, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = KlexiColors.TextDark)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        2 -> {
                            // Recomendaciones Content
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Text("Recomendaciones Terapéuticas", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)

                                Spacer(modifier = Modifier.height(12.dp))

                                stateManager.therapistNotes.firstOrNull()?.let { note ->
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(20.dp),
                                        color = KlexiColors.CardBackground
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(16.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Text("💡", fontSize = 28.sp)
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Column {
                                                Text("Sugerencia del Dr. Cesar para $studentName:", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    note.text,
                                                    fontSize = 14.sp,
                                                    color = KlexiColors.TextMuted
                                                )
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(20.dp),
                                    color = Color(0xFFF0FDF4)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text("📌", fontSize = 28.sp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text("Plan de Acción Diario:", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                "• Practicar 15 minutos en los juegos de Klexi diariamente.\n• Felicitar a $studentName al completar cada nivel.\n• Revisar las observaciones semanales del Dr. Cesar.",
                                                fontSize = 13.sp,
                                                color = KlexiColors.TextMuted
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Tutor Notification Modal
        if (showTutorNotifModal) {
            Dialog(onDismissRequest = { showTutorNotifModal = false }) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .shadow(12.dp, RoundedCornerShape(28.dp)),
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier
                            .padding(20.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🔔 Notificaciones del Dr. Cesar", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                            IconButton(onClick = { showTutorNotifModal = false }) {
                                Text("✕", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        if (stateManager.tutorNotifications.isEmpty()) {
                            Text("No hay notificaciones nuevas.", fontSize = 14.sp, color = KlexiColors.TextMuted)
                        } else {
                            stateManager.tutorNotifications.forEach { notif ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    shape = RoundedCornerShape(18.dp),
                                    color = KlexiColors.CardBackground
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text(notif.icon, fontSize = 28.sp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(notif.title, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                                            Text(notif.message, fontSize = 13.sp, color = KlexiColors.TextMuted, modifier = Modifier.padding(vertical = 4.dp))
                                            Text("Área: ${notif.area} • ${notif.timestamp}", fontSize = 10.sp, color = KlexiColors.PurplePrimary, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedButton(
                            onClick = { showTutorNotifModal = false },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Text("Cerrar", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabButton(title: String, active: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        color = if (active) Color.White else Color.Transparent,
        shadowElevation = if (active) 2.dp else 0.dp
    ) {
        Box(
            modifier = Modifier.padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = if (active) KlexiColors.PurplePrimary else KlexiColors.TextMuted
            )
        }
    }
}
