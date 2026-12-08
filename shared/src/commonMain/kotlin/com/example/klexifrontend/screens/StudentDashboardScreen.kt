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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.klexifrontend.components.*
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors

@Composable
fun StudentDashboardScreen(stateManager: AppStateManager) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth > 700.dp
        if (isWide) {
            DesktopStudentDashboard(stateManager)
        } else {
            MobileStudentDashboard(stateManager)
        }
    }
}

// ----------------------------------------------------
// MOBILE STUDENT DASHBOARD
// ----------------------------------------------------
@Composable
private fun MobileStudentDashboard(stateManager: AppStateManager) {
    var showNotificationModal by remember { mutableStateOf(false) }

    PlatformBackground(showBottomGround = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Header matching Image 2
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Left: Avatar + ¡Hola, Galilea! + Nivel 1
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(2.dp, KlexiColors.PurplePrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👧", fontSize = 30.sp)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = "¡Hola, ${stateManager.currentUser.fullName}!",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = KlexiColors.TextDark
                        )
                        Text(
                            text = "Nivel ${stateManager.currentUser.level}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.TextMuted
                        )
                    }
                }

                // Right: Star Points Badge + Notification Bell
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("⭐", fontSize = 15.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${stateManager.currentUser.points}",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = KlexiColors.TextDark
                            )
                        }
                    }

                    Box(modifier = Modifier.clickable { showNotificationModal = true }) {
                        IconButton(
                            onClick = { showNotificationModal = true },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .shadow(2.dp, CircleShape)
                        ) {
                            Text("🔔", fontSize = 20.sp)
                        }
                        if (stateManager.studentNotifications.isNotEmpty()) {
                            Badge(
                                modifier = Modifier.align(Alignment.TopEnd),
                                containerColor = Color(0xFFEF4444)
                            ) {
                                Text("${stateManager.studentNotifications.size}", color = Color.White, fontSize = 9.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Center Mascot Klexi
            KlexiChameleon(
                size = 150.dp,
                equippedAccessory = stateManager.equippedAccessory,
                isCheering = true
            )

            // Speech Bubble Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .shadow(4.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                color = Color.White
            ) {
                Box(
                    modifier = Modifier.padding(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "¿Lista para una nueva aventura?",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.TextDark,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Big Action Button: "Continuar aventura"
            Button(
                onClick = { stateManager.currentScreen = AppScreen.GAME_PLAY },
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .height(54.dp)
                    .shadow(6.dp, RoundedCornerShape(27.dp)),
                shape = RoundedCornerShape(27.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7C3AED))
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("▶️", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Continuar aventura",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // 4 Colorful Main Cards (2x2 Grid)
            Column(
                modifier = Modifier.fillMaxWidth(0.95f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ColoredActionTile(
                        title = "Juegos",
                        emoji = "🎮",
                        backgroundColor = Color(0xFF6C5CE7),
                        modifier = Modifier.weight(1f)
                    ) {
                        stateManager.currentScreen = AppScreen.GAME_PLAY
                    }

                    ColoredActionTile(
                        title = "Actividades",
                        emoji = "📖",
                        backgroundColor = Color(0xFF0D9488),
                        modifier = Modifier.weight(1f)
                    ) {
                        stateManager.currentScreen = AppScreen.GAME_PLAY
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ColoredActionTile(
                        title = "Logros",
                        emoji = "🏆",
                        backgroundColor = Color(0xFFD97706),
                        modifier = Modifier.weight(1f)
                    ) {
                        stateManager.currentScreen = AppScreen.KLEXI_SHOP
                    }

                    ColoredActionTile(
                        title = "Tienda",
                        emoji = "🛍️",
                        backgroundColor = Color(0xFFDB2777),
                        modifier = Modifier.weight(1f)
                    ) {
                        stateManager.currentScreen = AppScreen.KLEXI_SHOP
                    }
                }
            }

            // Bottom Progress Bar Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .shadow(6.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Nivel ${stateManager.currentUser.level}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.TextDark
                        )
                        Text(
                            text = "${stateManager.currentUser.points} / 200 pts",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.TextDark
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { stateManager.currentUser.points / 200f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = Color(0xFF7C3AED),
                        trackColor = Color(0xFFE2E8F0)
                    )
                }
            }
        }

        if (showNotificationModal) {
            NotificationModal(stateManager) { showNotificationModal = false }
        }
    }
}

// ----------------------------------------------------
// DESKTOP STUDENT DASHBOARD (With Interactive Tabs: Mi Panel, Mis Metas, Mi Avance, Logros, Tienda, Configuración)
// ----------------------------------------------------
@Composable
private fun DesktopStudentDashboard(stateManager: AppStateManager) {
    var showNotificationModal by remember { mutableStateOf(false) }
    var selectedDesktopTab by remember { mutableStateOf("Mi Panel") }
    var editedStudentName by remember { mutableStateOf(stateManager.currentUser.fullName) }
    var saveMessage by remember { mutableStateOf<String?>(null) }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(KlexiColors.SkyLight)
    ) {
        // Left Sidebar (Navigation matching user's image)
        Surface(
            modifier = Modifier
                .width(240.dp)
                .fillMaxHeight()
                .shadow(4.dp),
            color = Color(0xFFF3E8FF)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(3.dp, KlexiColors.PurplePrimary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👧", fontSize = 48.sp)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(stateManager.currentUser.fullName, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                Text("Tutor: Alejandro Lopez", fontSize = 12.sp, color = KlexiColors.TextMuted)
                Spacer(modifier = Modifier.height(6.dp))
                StarPointsBadge(level = stateManager.currentUser.level, points = stateManager.currentUser.points)

                Spacer(modifier = Modifier.height(28.dp))

                // Navigation Sidebar Items
                SidebarNavItem("🏠", "Mi Panel", selectedDesktopTab == "Mi Panel") { selectedDesktopTab = "Mi Panel" }
                SidebarNavItem("🎯", "Mis Metas", selectedDesktopTab == "Mis Metas") { selectedDesktopTab = "Mis Metas" }
                SidebarNavItem("📊", "Mi Avance", selectedDesktopTab == "Mi Avance") { selectedDesktopTab = "Mi Avance" }
                SidebarNavItem("🏆", "Logros", selectedDesktopTab == "Logros") {
                    selectedDesktopTab = "Logros"
                    stateManager.currentScreen = AppScreen.KLEXI_SHOP
                }
                SidebarNavItem("🏪", "Tienda", selectedDesktopTab == "Tienda") {
                    selectedDesktopTab = "Tienda"
                    stateManager.currentScreen = AppScreen.KLEXI_SHOP
                }
                SidebarNavItem("⚙️", "Configuración", selectedDesktopTab == "Configuración") { selectedDesktopTab = "Configuración" }
            }
        }

        // Main Desktop Body
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        KlexiChameleon(size = 50.dp, equippedAccessory = stateManager.equippedAccessory)
                        Spacer(modifier = Modifier.width(12.dp))
                        RainbowKlexiText(fontSize = 28.sp)
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        HeaderTab("Inicio", active = true) {}
                        HeaderTab("Juegos", active = false) { stateManager.currentScreen = AppScreen.GAME_PLAY }
                        HeaderTab("Actividades", active = false) { stateManager.currentScreen = AppScreen.GAME_PLAY }
                        HeaderTab("Logros", active = false) { stateManager.currentScreen = AppScreen.KLEXI_SHOP }
                        HeaderTab("Tienda", active = false) { stateManager.currentScreen = AppScreen.KLEXI_SHOP }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { showNotificationModal = true },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(KlexiColors.PurpleLight)
                        ) {
                            Text("🔔", fontSize = 22.sp)
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(KlexiColors.PurpleLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👧", fontSize = 26.sp)
                        }
                    }
                }
            }

            // Tab Content Switcher
            when (selectedDesktopTab) {
                "Mi Panel" -> {
                    // Platform Hero Background
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) {
                        PlatformBackground(showBottomGround = true, groundHeight = 40.dp) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 30.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                KlexiChameleon(
                                    size = 160.dp,
                                    equippedAccessory = stateManager.equippedAccessory,
                                    isCheering = true
                                )

                                Spacer(modifier = Modifier.width(20.dp))

                                Surface(
                                    shape = RoundedCornerShape(24.dp),
                                    color = Color.White,
                                    shadowElevation = 4.dp
                                ) {
                                    Column(modifier = Modifier.padding(18.dp)) {
                                        Text(
                                            "¡Hola, ${stateManager.currentUser.fullName}!",
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = KlexiColors.TextDark
                                        )
                                        Text(
                                            "Sigue aprendiendo con Klexi y el Dr. Cesar ❤️",
                                            fontSize = 16.sp,
                                            color = KlexiColors.PurplePrimary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        KlexiCard(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("📊", fontSize = 24.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Tu progreso", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                DonutProgressChart(percentage = 78, size = 110.dp)

                                Column {
                                    LegendItem(color = Color(0xFF22C55E), label = "Lectura")
                                    LegendItem(color = Color(0xFFA855F7), label = "Escritura")
                                    LegendItem(color = Color(0xFFFB923C), label = "Comprensión")
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            KlexiButton(
                                text = "Ver detalle  ➔",
                                onClick = { stateManager.currentScreen = AppScreen.TUTOR_PANEL },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        KlexiCard(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🎯", fontSize = 24.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Tus metas", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = KlexiColors.PurpleLight
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Leer un cuento sin errores", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                    Spacer(modifier = Modifier.height(12.dp))
                                    LinearProgressIndicator(
                                        progress = { 0.6f },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(12.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        color = Color(0xFF22C55E),
                                        trackColor = Color.White
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("3 / 5 ⭐", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.PurplePrimary)
                                }
                            }
                        }

                        KlexiCard(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🏆", fontSize = 24.sp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Tus logros", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("¡Excelente!", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                                Text(
                                    "Has desbloqueado nuevos accesorios para Klexi",
                                    fontSize = 13.sp,
                                    color = KlexiColors.TextMuted,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                KlexiButton(
                                    text = "Ver tienda  ➔",
                                    onClick = { stateManager.currentScreen = AppScreen.KLEXI_SHOP },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                "Mis Metas" -> {
                    // Mis Metas: Lo que necesitamos que logre el usuario
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp)
                    ) {
                        Text("🎯 Metas de Aprendizaje de ${stateManager.currentUser.fullName}", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                        Text("Objetivos pedagógicos y de lectura asignados por el Dr. Cesar", fontSize = 14.sp, color = KlexiColors.TextMuted)

                        Spacer(modifier = Modifier.height(20.dp))

                        val metas = listOf(
                            Triple("Meta 1: Leer un cuento sin errores", 0.60f, "3 / 5 cuentos leídos"),
                            Triple("Meta 2: Completar los 4 niveles de juegos de palabras", 1.0f, "4 / 4 completados ⭐"),
                            Triple("Meta 3: Identificar y asociar vocales y sílabas complejas", 0.80f, "8 / 10 completados"),
                            Triple("Meta 4: Practicar 15 minutos diarios de lectura guiada", 0.71f, "5 / 7 días completados")
                        )

                        metas.forEach { (title, progress, status) ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                shape = RoundedCornerShape(20.dp),
                                color = Color.White,
                                shadowElevation = 3.dp
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                    Spacer(modifier = Modifier.height(10.dp))
                                    LinearProgressIndicator(
                                        progress = { progress },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(12.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        color = if (progress >= 1f) Color(0xFF16A34A) else KlexiColors.PurplePrimary,
                                        trackColor = Color(0xFFF1F5F9)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(status, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = KlexiColors.PurplePrimary)
                                }
                            }
                        }
                    }
                }

                "Mi Avance" -> {
                    // Mi Avance: Gráfica colorida con porcentaje de cómo va subiendo o disminuyendo cada avance
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp)
                    ) {
                        Text("📊 Gráfica de Avances y Porcentajes", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                        Text("Evolución semanal de rendimiento por área de desarrollo", fontSize = 14.sp, color = KlexiColors.TextMuted)

                        Spacer(modifier = Modifier.height(24.dp))

                        val avances = listOf(
                            Quad("📖 Lectura y Decodificación", 0.85f, "+12% esta semana", Color(0xFF22C55E)),
                            Quad("✍️ Escritura y Trazos", 0.70f, "+8% esta semana", Color(0xFFA855F7)),
                            Quad("🧠 Comprensión de Textos", 0.75f, "+15% esta semana", Color(0xFFFB923C)),
                            Quad("⚡ Fluidez Fonológica", 0.80f, "-3% ajuste reciente", Color(0xFFEF4444))
                        )

                        avances.forEach { (area, percentage, trend, color) ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                shape = RoundedCornerShape(20.dp),
                                color = Color.White,
                                shadowElevation = 3.dp
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(area, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                        Text("${(percentage * 100).toInt()}%", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = color)
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    LinearProgressIndicator(
                                        progress = { percentage },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(14.dp)
                                            .clip(RoundedCornerShape(7.dp)),
                                        color = color,
                                        trackColor = Color(0xFFF1F5F9)
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(trend, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = color)
                                }
                            }
                        }
                    }
                }

                "Configuración" -> {
                    // Configuración: Modificar su nombre
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp)
                    ) {
                        Text("⚙️ Configuración del Perfil", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                        Text("Actualiza tu información personal en Klexi", fontSize = 14.sp, color = KlexiColors.TextMuted)

                        Spacer(modifier = Modifier.height(24.dp))

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            color = Color.White,
                            shadowElevation = 4.dp
                        ) {
                            Column(modifier = Modifier.padding(24.dp)) {
                                Text("Modificar Nombre del Alumno", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                                Spacer(modifier = Modifier.height(14.dp))

                                OutlinedTextField(
                                    value = editedStudentName,
                                    onValueChange = {
                                        editedStudentName = it
                                        saveMessage = null
                                    },
                                    label = { Text("Nombre Completo") },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    singleLine = true
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                if (saveMessage != null) {
                                    Text(
                                        text = saveMessage!!,
                                        color = Color(0xFF16A34A),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                }

                                KlexiButton(
                                    text = "Guardar Cambios 💾",
                                    onClick = {
                                        if (editedStudentName.isNotBlank()) {
                                            stateManager.currentUser = stateManager.currentUser.copy(
                                                fullName = editedStudentName.trim()
                                            )
                                            saveMessage = "¡Nombre actualizado con éxito!"
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Button(
                                    onClick = { stateManager.logout() },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                ) {
                                    Text("Cerrar Sesión 🚪", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showNotificationModal) {
            NotificationModal(stateManager) { showNotificationModal = false }
        }
    }
}

// Quad data class helper
private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
private fun ColoredActionTile(
    title: String,
    emoji: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(120.dp)
            .shadow(6.dp, RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = backgroundColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 28.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }
    }
}

@Composable
private fun NotificationModal(stateManager: AppStateManager, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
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
                    Text("🔔 Notificaciones e Insignias", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                    IconButton(onClick = onDismiss) {
                        Text("✕", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                stateManager.studentNotifications.forEach { notif ->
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
                            Text(notif.icon, fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(notif.title, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = KlexiColors.TextDark)
                                Text(notif.message, fontSize = 13.sp, color = KlexiColors.TextMuted, modifier = Modifier.padding(vertical = 4.dp))
                                Text(notif.timestamp, fontSize = 10.sp, color = KlexiColors.PurplePrimary, fontWeight = FontWeight.Bold)

                                if (notif.actionType == "SHOP") {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Button(
                                        onClick = {
                                            onDismiss()
                                            stateManager.currentScreen = AppScreen.KLEXI_SHOP
                                        },
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = KlexiColors.PurplePrimary)
                                    ) {
                                        Text("Ir a la Tienda 🏪", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Cerrar", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun SidebarNavItem(emoji: String, label: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = if (active) KlexiColors.PurplePrimary else Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                label,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = if (active) Color.White else KlexiColors.TextDark
            )
        }
    }
}

@Composable
private fun HeaderTab(label: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        color = if (active) KlexiColors.PurplePrimary else Color.Transparent
    ) {
        Text(
            label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = if (active) Color.White else KlexiColors.TextDark,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}
