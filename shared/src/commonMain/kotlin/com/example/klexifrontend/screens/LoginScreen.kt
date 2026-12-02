
package com.example.klexifrontend.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

@Composable
fun LoginScreen(stateManager: AppStateManager) {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    PlatformBackground(showBottomGround = true) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Barra superior

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        stateManager.currentScreen =
                            AppScreen.ROLE_SELECTION
                    },
                    enabled = !isLoading,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {

                    Text(
                        text = "←",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.TextDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Tarjeta principal

            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .shadow(
                        10.dp,
                        RoundedCornerShape(32.dp)
                    ),
                shape = RoundedCornerShape(32.dp),
                color = Color.White
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Avatar de Klexi

                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(KlexiColors.SkyLight)
                            .border(
                                3.dp,
                                KlexiColors.PurplePrimary,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        KlexiChameleon(
                            size = 80.dp,
                            equippedAccessory =
                                stateManager.equippedAccessory
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Título Klexi
                    Text(
                        text = "Klexi",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KlexiColors.TextDark
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Etiqueta Alex
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = KlexiColors.PurpleLight
                    ) {
                        Text(
                            text = "Alex",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.PurplePrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KlexiColors.TextDark
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Campo de usuario

                    OutlinedTextField(
                        value = username,
                        onValueChange = {
                            username = it
                            errorMessage = null
                        },
                        label = {
                            Text("Usuario")
                        },
                        leadingIcon = {
                            Text("👤")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor =
                                KlexiColors.PurplePrimary,
                            unfocusedBorderColor =
                                KlexiColors.CardBorder
                        ),
                        singleLine = true,
                        enabled = !isLoading
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Campo de contraseña

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            errorMessage = null
                        },
                        label = {
                            Text("Contraseña")
                        },
                        leadingIcon = {
                            Text("🔒")
                        },
                        trailingIcon = {

                            IconButton(
                                onClick = {
                                    showPassword = !showPassword
                                }
                            ) {

                                Text(
                                    if (showPassword) "👁️"
                                    else "🙈"
                                )
                            }
                        },
                        visualTransformation =
                            if (showPassword) {
                                VisualTransformation.None
                            } else {
                                PasswordVisualTransformation()
                            },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor =
                                KlexiColors.PurplePrimary,
                            unfocusedBorderColor =
                                KlexiColors.CardBorder
                        ),
                        singleLine = true,
                        enabled = !isLoading
                    )

                    // Mensajes de error

                    if (errorMessage != null) {

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFD32F2F),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Inicio de sesión

                    if (isLoading) {

                        CircularProgressIndicator(
                            color = KlexiColors.PurplePrimary,
                            modifier = Modifier.size(44.dp)
                        )

                    } else {

                        KlexiButton(
                            text = "Entrar",
                            onClick = {

                                if (
                                    username.isBlank() ||
                                    password.isBlank()
                                ) {

                                    errorMessage =
                                        "Ingresa tu usuario y contraseña"

                                    return@KlexiButton
                                }

                                coroutineScope.launch {

                                    isLoading = true
                                    errorMessage = null

                                    try {

                                        // Autenticar con Render

                                        val response =
                                            KlexiAuthService.login(
                                                usuario = username.trim(),
                                                contrasena = password
                                            )

                                        if (!response.exito) {

                                            errorMessage =
                                                response.mensaje

                                            return@launch
                                        }

                                        // Validar sesión JWT

                                        val sesion =
                                            KlexiAuthService.verificarSesion()

                                        if (!sesion.exito) {

                                            KlexiAuthService.logout()

                                            errorMessage =
                                                sesion.mensaje

                                            return@launch
                                        }

                                        // Obtener rol validado

                                        val resolvedRole =
                                            when (sesion.rolId) {

                                                1 -> UserRole.ALUMNO

                                                2 -> UserRole.TUTOR

                                                3 -> UserRole.TERAPEUTA

                                                4 -> UserRole.ADMIN

                                                else -> null
                                            }

                                        // Rechazar roles desconocidos

                                        if (resolvedRole == null) {

                                            KlexiAuthService.logout()

                                            errorMessage =
                                                "Rol de usuario no autorizado"

                                            return@launch
                                        }

                                        // Obtener identidad del usuario

                                        val usuarioId =
                                            sesion.usuarioId

                                        if (
                                            usuarioId == null ||
                                            usuarioId <= 0 ||
                                            usuarioId != response.usuarioId ||
                                            sesion.rolId != response.rolId
                                        ) {

                                            KlexiAuthService.logout()

                                            errorMessage =
                                                "Identidad de usuario no válida"

                                            return@launch
                                        }

                                        // Establecer sesión real

                                        stateManager.establishSession(
                                            usuarioId = usuarioId,
                                            nombreCompleto =
                                                response.nombreCompleto.orEmpty(),
                                            role = resolvedRole
                                        )

                                        // Limpiar contraseña

                                        password = ""
                                        showPassword = false

                                        // Abrir panel correspondiente

                                        stateManager.currentScreen =
                                            when (resolvedRole) {

                                                UserRole.ALUMNO ->
                                                    AppScreen.STUDENT_HOME

                                                UserRole.TUTOR ->
                                                    AppScreen.TUTOR_PANEL

                                                UserRole.ADMIN ->
                                                    AppScreen.ADMIN_PANEL

                                                UserRole.TERAPEUTA ->
                                                    AppScreen.THERAPIST_PANEL
                                            }

                                    } catch (e: CancellationException) {

                                        KlexiAuthService.logout()
                                        throw e

                                    } catch (e: Exception) {

                                        KlexiAuthService.logout()

                                        errorMessage =
                                            "No se pudo completar el inicio de sesión"

                                    } finally {

                                        isLoading = false
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Recuperación de contraseña

                    Text(
                        text = "¿Olvidaste tu contraseña?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = KlexiColors.PurplePrimary,
                        modifier = Modifier
                            .clickable {
                                if (!isLoading) {
                                    errorMessage =
                                        "Recuperación de contraseña no disponible temporalmente"
                                }
                            }
                            .padding(4.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    HorizontalDivider(
                        color = KlexiColors.CardBorder
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Botón de registro

                    OutlinedButton(
                        onClick = {
                            stateManager.currentScreen =
                                AppScreen.REGISTER_AGE
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = KlexiColors.PurplePrimary
                        ),
                        border = ButtonDefaults.outlinedButtonBorder.copy(
                            width = 2.dp
                        ),
                        enabled = !isLoading
                    ) {

                        Text(
                            text = "Registrarse",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
