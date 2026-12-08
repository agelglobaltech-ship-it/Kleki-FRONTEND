package com.example.klexifrontend

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.tooling.preview.Preview
import com.example.klexifrontend.screens.*
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiTheme

@Composable
@Preview
fun App() {

    val stateManager = remember {
        AppStateManager()
    }

    DisposableEffect(stateManager) {
        onDispose {
            stateManager.dispose()
        }
    }

    val screen = stateManager.currentScreen

    val requiredRole = when (screen) {

        AppScreen.STUDENT_HOME,
        AppScreen.GAME_PLAY,
        AppScreen.KLEXI_SHOP -> UserRole.ALUMNO

        AppScreen.TUTOR_PANEL -> UserRole.TUTOR

        AppScreen.ADMIN_PANEL -> UserRole.ADMIN

        AppScreen.THERAPIST_PANEL -> UserRole.TERAPEUTA

        else -> null
    }

    val authorized = requiredRole == null || (
        (KlexiAuthService.tieneSesion() || stateManager.currentUser.fullName.isNotBlank()) &&
        stateManager.selectedRole == requiredRole
    )

    LaunchedEffect(screen, authorized) {

        if (!authorized) {
            stateManager.logout()
        }
    }

    KlexiTheme {

        if (!authorized) {

            LoginScreen(stateManager)

        } else {

            when (screen) {

                AppScreen.WELCOME ->
                    WelcomeScreen(stateManager)

                AppScreen.ROLE_SELECTION ->
                    RoleSelectionScreen(stateManager)

                AppScreen.LOGIN ->
                    LoginScreen(stateManager)

                AppScreen.REGISTER_AGE ->
                    RegisterAgeScreen(stateManager)

                AppScreen.REGISTER_FORM ->
                    RegisterFormScreen(stateManager)

                AppScreen.STUDENT_HOME ->
                    StudentDashboardScreen(stateManager)

                AppScreen.GAME_PLAY ->
                    GamePlayScreen(stateManager)

                AppScreen.KLEXI_SHOP ->
                    KlexiShopScreen(stateManager)

                AppScreen.TUTOR_PANEL ->
                    TutorDashboardScreen(stateManager)

                AppScreen.ADMIN_PANEL ->
                    AdminDashboardScreen(stateManager)

                AppScreen.THERAPIST_PANEL ->
                    TherapistDashboardScreen(stateManager)
            }
        }

        val mensaje = stateManager.mensajeCierreSesion

        if (mensaje != null) {

            AlertDialog(

                onDismissRequest = {
                    if (!stateManager.cerrandoSesion) {
                        stateManager.limpiarMensajeCierreSesion()
                    }
                },

                title = {
                    Text("Cierre de sesión")
                },

                text = {
                    Text(mensaje)
                },

                confirmButton = {

                    TextButton(
                        enabled = !stateManager.cerrandoSesion,
                        onClick = {
                            stateManager.limpiarMensajeCierreSesion()
                        }
                    ) {
                        Text("Aceptar")
                    }
                }
            )
        }
    }
}
