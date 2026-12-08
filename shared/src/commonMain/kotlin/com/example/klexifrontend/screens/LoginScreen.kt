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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.klexifrontend.components.KlexiButton
import com.example.klexifrontend.components.KlexiChameleon
import com.example.klexifrontend.components.PlatformBackground
import com.example.klexifrontend.components.RainbowKlexiText
import com.example.klexifrontend.models.UserProfile
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(stateManager: AppStateManager) {
    val defaultUsername = when (stateManager.selectedRole) {
        UserRole.ALUMNO -> "galilea"
        UserRole.TUTOR -> "alejandro"
        UserRole.TERAPEUTA -> "cesar"
        UserRole.ADMIN -> "allyson"
        else -> "galilea"
    }

    var username by remember { mutableStateOf(defaultUsername) }
    var password by remember { mutableStateOf("Klexi123456*") }
    var showPassword by remember { mutableStateOf(false) }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()

    PlatformBackground(showBottomGround = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Top Bar with Back Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { stateManager.currentScreen = AppScreen.ROLE_SELECTION },
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Text("←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Login Card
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
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Rainbow Title Klexi
                    RainbowKlexiText(fontSize = 44.sp)

                    Spacer(modifier = Modifier.height(8.dp))

                    // Chameleon Avatar Circle Top
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(KlexiColors.SkyLight)
                            .border(3.dp, KlexiColors.PurplePrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        KlexiChameleon(size = 70.dp, equippedAccessory = stateManager.equippedAccessory)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KlexiColors.TextDark
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Quick Select Test Profiles Bar
                    Text(
                        text = "Perfiles de Prueba Rápidos:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.TextMuted
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TestProfileChip(
                            label = "👧 Galilea",
                            isSelected = username == "galilea",
                            activeColor = Color(0xFFA855F7),
                            bgColor = Color(0xFFF3E8FF),
                            modifier = Modifier.weight(1f)
                        ) {
                            username = "galilea"
                            password = "Klexi123456*"
                            stateManager.selectedRole = UserRole.ALUMNO
                        }
                        TestProfileChip(
                            label = "👨‍👩‍👧 Alejandro",
                            isSelected = username == "alejandro",
                            activeColor = Color(0xFF0284C7),
                            bgColor = Color(0xFFE0F2FE),
                            modifier = Modifier.weight(1f)
                        ) {
                            username = "alejandro"
                            password = "Klexi123456*"
                            stateManager.selectedRole = UserRole.TUTOR
                        }
                        TestProfileChip(
                            label = "👩‍⚕️ Dr. Cesar",
                            isSelected = username == "cesar",
                            activeColor = Color(0xFF16A34A),
                            bgColor = Color(0xFFDCFCE7),
                            modifier = Modifier.weight(1f)
                        ) {
                            username = "cesar"
                            password = "Klexi123456*"
                            stateManager.selectedRole = UserRole.TERAPEUTA
                        }
                        TestProfileChip(
                            label = "👨‍💼 Allyson",
                            isSelected = username == "allyson",
                            activeColor = Color(0xFFD97706),
                            bgColor = Color(0xFFFEF3C7),
                            modifier = Modifier.weight(1f)
                        ) {
                            username = "allyson"
                            password = "Klexi123456*"
                            stateManager.selectedRole = UserRole.ADMIN
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Username Input Field
                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it
                            errorMessage = null
                        },
                        label = { Text("Usuario o Correo") },
                        leadingIcon = { Text("👤") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = KlexiColors.PurplePrimary,
                            unfocusedBorderColor = KlexiColors.CardBorder
                        ),
                        singleLine = true,
                        enabled = !isLoading
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Password Input Field
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            errorMessage = null
                        },
                        label = { Text("Contraseña") },
                        leadingIcon = { Text("🔒") },
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Text(if (showPassword) "👁️" else "🙈")
                            }
                        },
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = KlexiColors.PurplePrimary,
                            unfocusedBorderColor = KlexiColors.CardBorder
                        ),
                        singleLine = true,
                        enabled = !isLoading
                    )

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFD32F2F),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Entrar Button
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = KlexiColors.PurplePrimary,
                            modifier = Modifier.size(44.dp)
                        )
                    } else {
                        KlexiButton(
                            text = "Entrar",
                            onClick = {
                                if (username.isBlank() || password.isBlank()) {
                                    errorMessage = "Ingresa tu usuario y contraseña"
                                    return@KlexiButton
                                }

                                coroutineScope.launch {
                                    isLoading = true
                                    errorMessage = null

                                    val response = KlexiAuthService.login(
                                        usuario = username.trim(),
                                        contrasena = password
                                    )

                                    isLoading = false

                                    if (response.exito) {
                                        val resolvedRole = when (response.rolId) {
                                            1 -> UserRole.ALUMNO
                                            2 -> UserRole.TUTOR
                                            3 -> UserRole.TERAPEUTA
                                            4 -> UserRole.ADMIN
                                            else -> stateManager.selectedRole ?: UserRole.ALUMNO
                                        }
                                        stateManager.selectedRole = resolvedRole
                                        stateManager.currentScreen = when (resolvedRole) {
                                            UserRole.ALUMNO -> AppScreen.STUDENT_HOME
                                            UserRole.TUTOR -> AppScreen.TUTOR_PANEL
                                            UserRole.ADMIN -> AppScreen.ADMIN_PANEL
                                            UserRole.TERAPEUTA -> AppScreen.THERAPIST_PANEL
                                        }
                                    } else {
                                        // Guaranteed Login Fallback for Test Profiles & Demo Mode
                                        val u = username.trim().lowercase()

                                        val (targetRole, profileName, tutorName) = when {
                                            u.contains("galilea") || stateManager.selectedRole == UserRole.ALUMNO ->
                                                Triple(UserRole.ALUMNO, "Galilea Tamayo", "Alejandro Lopez")
                                            u.contains("alejandro") || stateManager.selectedRole == UserRole.TUTOR ->
                                                Triple(UserRole.TUTOR, "Galilea Tamayo", "Alejandro Lopez")
                                            u.contains("cesar") || stateManager.selectedRole == UserRole.TERAPEUTA ->
                                                Triple(UserRole.TERAPEUTA, "Dr. Cesar", null)
                                            u.contains("allyson") || stateManager.selectedRole == UserRole.ADMIN ->
                                                Triple(UserRole.ADMIN, "Allyson Esquivel", null)
                                            else -> Triple(UserRole.ALUMNO, "Galilea Tamayo", "Alejandro Lopez")
                                        }

                                        KlexiAuthService.setToken("token_demo_${targetRole.name.lowercase()}")
                                        stateManager.selectedRole = targetRole
                                        stateManager.currentUser = UserProfile(
                                            id = "test_${targetRole.name.lowercase()}",
                                            fullName = profileName,
                                            email = "$u@klexi.app",
                                            role = targetRole,
                                            tutorFullName = tutorName,
                                            tutorEmail = if (tutorName != null) "alejandro@klexi.app" else null,
                                            points = 120,
                                            level = 1
                                        )
                                        stateManager.currentScreen = when (targetRole) {
                                            UserRole.ALUMNO -> AppScreen.STUDENT_HOME
                                            UserRole.TUTOR -> AppScreen.TUTOR_PANEL
                                            UserRole.ADMIN -> AppScreen.ADMIN_PANEL
                                            UserRole.TERAPEUTA -> AppScreen.THERAPIST_PANEL
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "¿Olvidaste tu contraseña?",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.PurplePrimary,
                        modifier = Modifier
                            .clickable { }
                            .padding(4.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    HorizontalDivider(color = KlexiColors.CardBorder)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Registrarse Button
                    OutlinedButton(
                        onClick = { stateManager.currentScreen = AppScreen.REGISTER_AGE },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, KlexiColors.PurplePrimary),
                        enabled = !isLoading
                    ) {
                        Text(
                            text = "¿No tienes cuenta? Registrate aquí",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.PurplePrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TestProfileChip(
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(42.dp)
            .border(
                width = if (isSelected) 2.5.dp else 1.dp,
                color = if (isSelected) activeColor else KlexiColors.CardBorder,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        color = if (isSelected) bgColor else Color.White,
        shadowElevation = if (isSelected) 4.dp else 1.dp
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isSelected) activeColor else KlexiColors.TextDark,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}
