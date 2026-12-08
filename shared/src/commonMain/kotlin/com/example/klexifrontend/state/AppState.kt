package com.example.klexifrontend.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.example.klexifrontend.models.AccessoryType
import com.example.klexifrontend.models.AdminUserSummary
import com.example.klexifrontend.models.AgeRange
import com.example.klexifrontend.models.KlexiShopItem
import com.example.klexifrontend.models.StudentFailureReport
import com.example.klexifrontend.models.StudentNotification
import com.example.klexifrontend.models.TherapistNote
import com.example.klexifrontend.models.TutorNotification
import com.example.klexifrontend.models.UserProfile
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel

enum class AppScreen {
    WELCOME,
    ROLE_SELECTION,
    LOGIN,
    REGISTER_AGE,
    REGISTER_FORM,
    STUDENT_HOME,
    GAME_PLAY,
    KLEXI_SHOP,
    TUTOR_PANEL,
    ADMIN_PANEL,
    THERAPIST_PANEL
}

class AppStateManager {

    private val sessionScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    var currentScreen by mutableStateOf(AppScreen.WELCOME)

    var selectedRole by mutableStateOf<UserRole?>(null)

    var cerrandoSesion by mutableStateOf(false)
        private set

    var mensajeCierreSesion by mutableStateOf<String?>(null)
        private set

    // PERFIL INICIAL

    private fun emptyProfile(): UserProfile {

        return UserProfile(
            id = "",
            fullName = "",
            email = "",
            role = UserRole.ALUMNO,
            ageRange = null,
            tutorFullName = null,
            tutorEmail = null,
            points = 0,
            level = 1
        )
    }

    var currentUser by mutableStateOf(emptyProfile())

    // FORMULARIO DE REGISTRO

    var regAgeRange by mutableStateOf<AgeRange?>(null)
    var regFullName by mutableStateOf("")
    var regEmail by mutableStateOf("")
    var regPassword by mutableStateOf("")
    var regTutorFullName by mutableStateOf("")
    var regTutorEmail by mutableStateOf("")
    var regError by mutableStateOf<String?>(null)

    // PERSONALIZACION DE KLEXI

    var equippedAccessory by mutableStateOf<AccessoryType?>(
        AccessoryType.HAT
    )

    var klexiBodyColor by mutableStateOf(
        Color(0xFF20C997)
    )

    private fun initialShopItems(): List<KlexiShopItem> {
        return listOf(
            KlexiShopItem("1", "Sombrero Mágico", AccessoryType.HAT, 100, unlockLevel = 1, emoji = "🧙‍♂️", isUnlocked = true, isEquipped = true),
            KlexiShopItem("2", "Gafas de Sol Cool", AccessoryType.GLASSES, 80, unlockLevel = 2, emoji = "🕶️", isUnlocked = false, isEquipped = false),
            KlexiShopItem("3", "Moño Coqueta", AccessoryType.BOW, 50, unlockLevel = 3, emoji = "🎀", isUnlocked = false, isEquipped = false),
            KlexiShopItem("4", "Corona Real", AccessoryType.CROWN, 150, unlockLevel = 4, emoji = "👑", isUnlocked = false, isEquipped = false),
            KlexiShopItem("5", "Gorra Deportiva", AccessoryType.CAP, 60, unlockLevel = 5, emoji = "🧢", isUnlocked = false, isEquipped = false),
            KlexiShopItem("6", "Bufanda Mágica", AccessoryType.SCARF, 70, unlockLevel = 6, emoji = "🧣", isUnlocked = false, isEquipped = false),
            KlexiShopItem("7", "Birrete de Graduado", AccessoryType.GRADUATION_CAP, 120, unlockLevel = 7, emoji = "🎓", isUnlocked = false, isEquipped = false),
            KlexiShopItem("8", "Sombrero Pirata", AccessoryType.PIRATE_HAT, 140, unlockLevel = 8, emoji = "🏴‍☠️", isUnlocked = false, isEquipped = false),
            KlexiShopItem("9", "Gorro Festivo", AccessoryType.SANTA_HAT, 90, unlockLevel = 9, emoji = "🎅", isUnlocked = false, isEquipped = false),
            KlexiShopItem("10", "Capa de Superhéroe", AccessoryType.HERO_CAPE, 200, unlockLevel = 10, emoji = "🦸", isUnlocked = false, isEquipped = false)
        )
    }

    var shopItems by mutableStateOf(initialShopItems())

    var showRewardPopup by mutableStateOf(false)

    var justUnlockedItem by mutableStateOf<KlexiShopItem?>(null)

    fun unlockItemForLevel(levelNumber: Int) {
        val targetItem = shopItems.find { it.unlockLevel == levelNumber }
        if (targetItem != null && !targetItem.isUnlocked) {
            shopItems = shopItems.map {
                if (it.id == targetItem.id) {
                    it.copy(isUnlocked = true, isEquipped = true)
                } else if (it.type == targetItem.type) {
                    it.copy(isEquipped = false)
                } else it
            }
            equippedAccessory = targetItem.type
            justUnlockedItem = targetItem.copy(isUnlocked = true, isEquipped = true)
            showRewardPopup = true

            // Notificación interactiva automática al alumno
            addStudentNotification(
                title = "¡Logro Desbloqueado! ${targetItem.emoji}",
                message = "Superaste el Nivel $levelNumber y desbloqueaste el accesorio '${targetItem.name}' para Klexi.",
                icon = targetItem.emoji,
                actionType = "SHOP"
            )
        }
    }

    // NOTIFICACIONES INTERACTIVAS DEL ALUMNO
    var studentNotifications by mutableStateOf(
        listOf(
            StudentNotification(
                id = "1",
                title = "¡Logro y Accesorio Desbloqueado! 🕶️",
                message = "Pasaste el Nivel 1 y desbloqueaste las Gafas de Sol Cool para Klexi.",
                icon = "🎉",
                timestamp = "Hace 5 minutos",
                actionType = "SHOP"
            ),
            StudentNotification(
                id = "2",
                title = "Nueva Observación del Dr. Cesar 📝",
                message = "El Dr. Cesar envió una sugerencia terapéutica para ti y tu papá Alejandro Lopez.",
                icon = "📝",
                timestamp = "Hoy",
                actionType = "NOTES"
            )
        )
    )

    fun addStudentNotification(title: String, message: String, icon: String = "🎉", actionType: String? = null) {
        val newNotif = StudentNotification(
            id = "${studentNotifications.size + 1}",
            title = title,
            message = message,
            icon = icon,
            timestamp = "Ahora mismo",
            actionType = actionType
        )
        studentNotifications = listOf(newNotif) + studentNotifications
    }

    // NOTIFICACIONES Y OBSERVACIONES DEL TUTOR (Alejandro Lopez)
    var tutorNotifications by mutableStateOf(
        listOf(
            TutorNotification(
                id = "1",
                title = "Observación del Dr. Cesar (Lectura)",
                message = "Excelente progreso en fluidez de lectura de palabras cortas y asociación de sonidos.",
                icon = "📝",
                timestamp = "Hoy, 10:30 AM",
                area = "Lectura"
            )
        )
    )

    // REPORTES AUTOMATICOS DE FALLOS PARA EL TERAPEUTA
    var studentFailureReports by mutableStateOf(
        listOf(
            StudentFailureReport(
                id = "1",
                studentName = "Galilea Tamayo",
                tutorName = "Alejandro Lopez",
                ageRange = "Niñez Intermedia (6-8 años)",
                gameTitle = "Nivel 3 - Completar Palabras (G_TO)",
                questionPrompt = "Completa la palabra: G _ T O",
                selectedAnswer = "E (GETO)",
                correctAnswer = "A (GATO)",
                area = "Escritura",
                timestamp = "Hoy, 10:45 AM"
            )
        )
    )

    fun reportStudentFailure(
        gameTitle: String,
        questionPrompt: String,
        selectedAnswer: String,
        correctAnswer: String,
        area: String
    ) {
        val student = if (currentUser.fullName.isNotBlank()) currentUser.fullName else "Galilea Tamayo"
        val tutor = currentUser.tutorFullName ?: "Alejandro Lopez"
        val report = StudentFailureReport(
            id = "${studentFailureReports.size + 1}",
            studentName = student,
            tutorName = tutor,
            ageRange = currentUser.ageRange?.label ?: "Niñez Intermedia (6-8 años)",
            gameTitle = gameTitle,
            questionPrompt = questionPrompt,
            selectedAnswer = selectedAnswer,
            correctAnswer = correctAnswer,
            area = area,
            timestamp = "Hoy, 11:15 AM"
        )
        studentFailureReports = listOf(report) + studentFailureReports
    }

    // USUARIOS ADMINISTRATIVOS

    var adminUsers by mutableStateOf(
        emptyList<AdminUserSummary>()
    )

    // NOTAS DE TERAPEUTAS (Inicializadas con seguimiento para Galilea Tamayo por el Dr. Cesar)

    var therapistNotes by mutableStateOf(
        listOf(
            TherapistNote(
                id = "1",
                studentName = "Galilea Tamayo",
                date = "Hoy, 10:30 AM",
                text = "Excelente progreso en fluidez de lectura de palabras cortas y asociación de sonidos. Se recomienda continuar con ejercicios de sílabas trabadas.",
                area = "Lectura"
            ),
            TherapistNote(
                id = "2",
                studentName = "Galilea Tamayo",
                date = "Ayer",
                text = "Sugerencia terapéutica: Practicar juegos de rimas y completar palabras 15 minutos diarios para fortalecer la comprensión de textos y escritura.",
                area = "Comprensión"
            )
        )
    )

    // VALIDACION DE CONTRASENA

    fun validatePassword(password: String): Boolean {
        val lengthOk = password.length >= 8
        val upperOk = password.any { it.isUpperCase() }
        val digitOk = password.any { it.isDigit() }
        val specialChars = setOf('*', '#', '$', '%', '&', '@', '!')
        val specialOk = password.any { it in specialChars }
        return lengthOk && upperOk && digitOk && specialOk
    }

    // DESHABILITAR REGISTRO LOCAL

    fun attemptRegister(): Boolean {

        regError =
            "El registro debe realizarse mediante el servidor Klexi."

        return false
    }

    // ESTABLECER SESION AUTENTICADA

    fun establishSession(
        usuarioId: Int,
        nombreCompleto: String,
        role: UserRole
    ) {

        selectedRole = role

        mensajeCierreSesion = null

        currentUser = UserProfile(
            id = usuarioId.toString(),
            fullName = nombreCompleto,
            email = "",
            role = role,
            ageRange = null,
            tutorFullName = null,
            tutorEmail = null,
            points = 0,
            level = 1
        )
    }

    // LIMPIAR FORMULARIO

    fun clearRegistration() {

        regAgeRange = null
        regFullName = ""
        regEmail = ""
        regPassword = ""
        regTutorFullName = ""
        regTutorEmail = ""
        regError = null
    }

    // LIMPIAR SESION LOCAL

    fun logout() {

        KlexiAuthService.logout()

        selectedRole = null

        currentUser = emptyProfile()

        clearRegistration()

        equippedAccessory = AccessoryType.HAT

        klexiBodyColor = Color(0xFF20C997)

        shopItems = initialShopItems()

        showRewardPopup = false

        justUnlockedItem = null

        adminUsers = emptyList()

        therapistNotes = emptyList()

        currentScreen = AppScreen.ROLE_SELECTION
    }

    // CIERRE DE SESION SEGURO

    fun cerrarSesionSegura(scope: CoroutineScope = sessionScope) {

        if (cerrandoSesion) {
            return
        }

        val token = KlexiAuthService.obtenerToken()

        mensajeCierreSesion = null

        // Eliminar inmediatamente los datos locales

        logout()

        if (token.isNullOrBlank()) {
            return
        }

        cerrandoSesion = true

        mensajeCierreSesion =
            "Sesión local cerrada. Verificando revocación."

        scope.launch {

            try {

                val respuesta =
                    KlexiAuthService.cerrarSesionRemota(token)

                if (!KlexiAuthService.tieneSesion()) {

                    mensajeCierreSesion =
                        if (respuesta.exito) {

                            "Sesión cerrada correctamente"

                        } else {

                            "Sesión local cerrada. " +
                            "No se pudo confirmar la revocación en el servidor."
                        }
                }

            } finally {

                cerrandoSesion = false
            }
        }
    }

    // LIMPIAR MENSAJE DE CIERRE

    fun dispose() {
        sessionScope.cancel()
    }

    fun limpiarMensajeCierreSesion() {

        mensajeCierreSesion = null
    }

    // TIENDA DE ACCESORIOS
    // Funcionalidad local de demostracion

    fun buyOrEquipItem(item: KlexiShopItem) {

        if (!KlexiAuthService.tieneSesion()) {
            logout()
            return
        }

        if (selectedRole != UserRole.ALUMNO) {
            return
        }

        if (item.isUnlocked) {

            equippedAccessory =
                if (item.isEquipped) null else item.type

            shopItems = shopItems.map {

                if (it.id == item.id) {

                    it.copy(
                        isEquipped = !item.isEquipped
                    )

                } else if (it.type == item.type) {

                    it.copy(isEquipped = false)

                } else {

                    it
                }
            }

        } else {

            if (currentUser.points >= item.price) {

                currentUser = currentUser.copy(
                    points = currentUser.points - item.price
                )

                equippedAccessory = item.type

                shopItems = shopItems.map {

                    if (it.id == item.id) {

                        it.copy(
                            isUnlocked = true,
                            isEquipped = true
                        )

                    } else if (it.type == item.type) {

                        it.copy(isEquipped = false)

                    } else {

                        it
                    }
                }

                justUnlockedItem = item

                showRewardPopup = true
            }
        }
    }

    // BLOQUEO ADMINISTRATIVO LOCAL
    // Pendiente de conectar con el backend

    fun toggleUserLock(userId: String) {

        if (!KlexiAuthService.tieneSesion()) {
            logout()
            return
        }

        if (selectedRole != UserRole.ADMIN) {
            return
        }

        adminUsers = adminUsers.map {

            if (it.id == userId) {

                val newLock = !it.isLocked

                it.copy(
                    isLocked = newLock,
                    statusText =
                        if (newLock) "Bloqueado"
                        else "Activo"
                )

            } else {

                it
            }
        }
    }

    // NOTAS LOCALES DEL TERAPEUTA

    fun addTherapistNote(text: String, area: String, studentName: String = "Galilea Tamayo") {
        if (text.isNotBlank()) {
            val cleanText = text.trim()
            val newNote = TherapistNote(
                id = "${therapistNotes.size + 1}",
                studentName = if (studentName.isBlank()) "Galilea Tamayo" else studentName,
                date = "Hoy, 11:00 AM",
                text = cleanText,
                area = area
            )
            therapistNotes = listOf(newNote) + therapistNotes

            val tutorNotif = TutorNotification(
                id = "${tutorNotifications.size + 1}",
                title = "Nueva Observación del Dr. Cesar ($area)",
                message = cleanText,
                icon = "📝",
                timestamp = "Ahora mismo",
                area = area
            )
            tutorNotifications = listOf(tutorNotif) + tutorNotifications

            addStudentNotification(
                title = "Nueva Nota del Dr. Cesar 📝",
                message = cleanText,
                icon = "📝",
                actionType = "NOTES"
            )
        }
    }
}


