
package com.example.klexifrontend.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.example.klexifrontend.models.AccessoryType
import com.example.klexifrontend.models.AdminUserSummary
import com.example.klexifrontend.models.AgeRange
import com.example.klexifrontend.models.KlexiShopItem
import com.example.klexifrontend.models.TherapistNote
import com.example.klexifrontend.models.UserProfile
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService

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

    var currentScreen by mutableStateOf(AppScreen.WELCOME)

    var selectedRole by mutableStateOf<UserRole?>(null)

    // Perfil inicial sin datos personales simulados

    var currentUser by mutableStateOf(
        UserProfile(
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
    )

    // Estado del formulario de registro

    var regAgeRange by mutableStateOf<AgeRange?>(null)
    var regFullName by mutableStateOf("")
    var regEmail by mutableStateOf("")
    var regPassword by mutableStateOf("")
    var regTutorFullName by mutableStateOf("")
    var regTutorEmail by mutableStateOf("")
    var regError by mutableStateOf<String?>(null)

    // Personalización de Klexi

    var equippedAccessory by mutableStateOf<AccessoryType?>(
        AccessoryType.HAT
    )

    var klexiBodyColor by mutableStateOf(
        Color(0xFF20C997)
    )

    private fun initialShopItems(): List<KlexiShopItem> {
        return listOf(
            KlexiShopItem(
                "1",
                "Sombrero Mágico",
                AccessoryType.HAT,
                100,
                isUnlocked = true,
                isEquipped = true
            ),
            KlexiShopItem(
                "2",
                "Gafas de Sol",
                AccessoryType.GLASSES,
                80,
                isUnlocked = false,
                isEquipped = false
            ),
            KlexiShopItem(
                "3",
                "Moño Rosado",
                AccessoryType.BOW,
                50,
                isUnlocked = false,
                isEquipped = false
            ),
            KlexiShopItem(
                "4",
                "Corona Real",
                AccessoryType.CROWN,
                150,
                isUnlocked = false,
                isEquipped = false
            )
        )
    }

    var shopItems by mutableStateOf(initialShopItems())

    var showRewardPopup by mutableStateOf(false)

    var justUnlockedItem by mutableStateOf<KlexiShopItem?>(null)

    // Usuarios administrativos
    // Pendiente de conectar con el backend

    var adminUsers by mutableStateOf(
        emptyList<AdminUserSummary>()
    )

    // Notas de terapeutas
    // Pendiente de conectar con el backend

    var therapistNotes by mutableStateOf(
        emptyList<TherapistNote>()
    )

    // Validación de contraseña

    fun validatePassword(password: String): Boolean {

        val lengthOk = password.length in 12..128

        val upperOk = password.any {
            it.isUpperCase()
        }

        val digitOk = password.any {
            it.isDigit()
        }

        val specialChars = setOf(
            '*', '#', '$', '%', '@', '!'
        )

        val specialOk = password.any {
            it in specialChars
        }

        return lengthOk &&
                upperOk &&
                digitOk &&
                specialOk
    }

    // Deshabilitar el registro local simulado

    fun attemptRegister(): Boolean {

        regError =
            "El registro debe realizarse mediante el servidor Klexi."

        return false
    }

    // Registrar la identidad autenticada

    fun establishSession(
        usuarioId: Int,
        nombreCompleto: String,
        role: UserRole
    ) {

        selectedRole = role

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

    // Limpiar formulario de registro

    fun clearRegistration() {

        regAgeRange = null
        regFullName = ""
        regEmail = ""
        regPassword = ""
        regTutorFullName = ""
        regTutorEmail = ""
        regError = null
    }

    // Cerrar sesión

    fun logout() {

        KlexiAuthService.logout()

        selectedRole = null

        currentUser = UserProfile(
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

    // Tienda de accesorios
    // Funcionalidad local de demostración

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
                    it.copy(isEquipped = !item.isEquipped)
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

    // Bloqueo administrativo local
    // Pendiente de implementación en el backend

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

    // Notas locales del terapeuta
    // Pendiente de persistencia y autorización remota

    fun addTherapistNote(text: String, area: String) {

        if (!KlexiAuthService.tieneSesion()) {
            logout()
            return
        }

        if (selectedRole != UserRole.TERAPEUTA) {
            return
        }

        if (text.isNotBlank()) {

            val newNote = TherapistNote(
                id = "${therapistNotes.size + 1}",
                studentName = currentUser.fullName,
                date = "Hoy",
                text = text,
                area = area
            )

            therapistNotes =
                listOf(newNote) + therapistNotes
        }
    }
}
