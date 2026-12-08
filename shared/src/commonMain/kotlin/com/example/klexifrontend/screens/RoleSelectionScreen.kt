package com.example.klexifrontend.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.klexifrontend.components.KlexiButton
import com.example.klexifrontend.components.PlatformBackground
import com.example.klexifrontend.models.UserProfile
import com.example.klexifrontend.models.UserRole
import com.example.klexifrontend.network.KlexiAuthService
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors

data class ProfileOption(
    val id: String,
    val name: String,
    val roleName: String,
    val emoji: String,
    val circleBg: Color,
    val badgeBg: Color,
    val badgeTextColor: Color,
    val role: UserRole
)

@Composable
fun RoleSelectionScreen(stateManager: AppStateManager) {
    val profiles = remember {
        listOf(
            ProfileOption("1", "Galilea", "Usuario", "👧", Color(0xFFE9D5FF), Color(0xFFF3E8FF), Color(0xFF7E22CE), UserRole.ALUMNO),
            ProfileOption("2", "Alejandra", "Tutor", "👨‍👩‍👧", Color(0xFFA7F3D0), Color(0xFFDCFCE7), Color(0xFF15803D), UserRole.TUTOR),
            ProfileOption("3", "Terapeuta", "Terapeuta", "👩‍⚕️", Color(0xFFFBCFE8), Color(0xFFFCE7F3), Color(0xFFBE185D), UserRole.TERAPEUTA),
            ProfileOption("4", "Allys", "Admin", "👨‍💼", Color(0xFFFEF08A), Color(0xFFFEF9C3), Color(0xFFB45309), UserRole.ADMIN)
        )
    }

    var selectedProfile by remember { mutableStateOf(profiles.first()) }

    PlatformBackground(showBottomGround = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Top Bar with Back Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { stateManager.currentScreen = AppScreen.WELCOME },
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .shadow(4.dp, CircleShape)
                ) {
                    Text("←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = KlexiColors.TextDark)
                }
            }

            // Center Column matching Image 1
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¿Quién usará Klexi?",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = KlexiColors.TextDark,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Toca tu perfil para entrar",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = KlexiColors.TextMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                )

                // 2x2 Grid of Profile Cards
                val row1 = profiles.take(2)
                val row2 = profiles.drop(2)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row1.forEach { profile ->
                        ProfileCard(
                            profile = profile,
                            isSelected = selectedProfile.id == profile.id,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedProfile = profile
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row2.forEach { profile ->
                        ProfileCard(
                            profile = profile,
                            isSelected = selectedProfile.id == profile.id,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedProfile = profile
                        }
                    }
                }
            }

            // Bottom Action Button matching Image 1 ("Entrar como Galilea")
            KlexiButton(
                text = "Entrar como ${selectedProfile.name}",
                onClick = {
                    val role = selectedProfile.role
                    stateManager.selectedRole = role
                    KlexiAuthService.setToken("token_demo_${role.name.lowercase()}")

                    val fullName = when (role) {
                        UserRole.ALUMNO -> "Galilea Tamayo"
                        UserRole.TUTOR -> "Alejandro Lopez"
                        UserRole.TERAPEUTA -> "Dr. Cesar"
                        UserRole.ADMIN -> "Allyson Esquivel"
                    }

                    stateManager.currentUser = UserProfile(
                        id = "test_${role.name.lowercase()}",
                        fullName = fullName,
                        email = "${selectedProfile.name.lowercase()}@klexi.app",
                        role = role,
                        tutorFullName = if (role == UserRole.ALUMNO) "Alejandro Lopez" else null,
                        points = 120,
                        level = 1
                    )

                    stateManager.currentScreen = when (role) {
                        UserRole.ALUMNO -> AppScreen.STUDENT_HOME
                        UserRole.TUTOR -> AppScreen.TUTOR_PANEL
                        UserRole.ADMIN -> AppScreen.ADMIN_PANEL
                        UserRole.TERAPEUTA -> AppScreen.THERAPIST_PANEL
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )
        }
    }
}

@Composable
private fun ProfileCard(
    profile: ProfileOption,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(160.dp)
            .shadow(if (isSelected) 8.dp else 4.dp, RoundedCornerShape(24.dp))
            .border(
                width = if (isSelected) 3.dp else 1.5.dp,
                color = if (isSelected) KlexiColors.PurplePrimary else KlexiColors.CardBorder,
                shape = RoundedCornerShape(24.dp)
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Avatar Circle Background
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(profile.circleBg),
                contentAlignment = Alignment.Center
            ) {
                Text(profile.emoji, fontSize = 34.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = profile.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = KlexiColors.TextDark,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = profile.badgeBg
            ) {
                Text(
                    text = profile.roleName,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = profile.badgeTextColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp)
                )
            }
        }
    }
}
