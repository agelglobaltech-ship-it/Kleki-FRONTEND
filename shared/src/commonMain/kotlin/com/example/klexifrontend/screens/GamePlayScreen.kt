package com.example.klexifrontend.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.klexifrontend.components.KlexiButton
import com.example.klexifrontend.components.KlexiChameleon
import com.example.klexifrontend.components.PlatformBackground
import com.example.klexifrontend.components.StarPointsBadge
import com.example.klexifrontend.models.GameQuestion
import com.example.klexifrontend.state.AppScreen
import com.example.klexifrontend.state.AppStateManager
import com.example.klexifrontend.theme.KlexiColors

@Composable
fun GamePlayScreen(stateManager: AppStateManager) {
    var selectedAgeCategory by remember { mutableStateOf("6-8 años") }

    val allQuestionsMap = remember {
        mapOf(
            "3-5 años" to listOf(
                GameQuestion("1", "Identifica la fruta redonda y roja", "🍎", "Manzana", listOf("Manzana", "Plátano", "Uva"), area = "Lectura", ageCategory = "3-5 años"),
                GameQuestion("2", "Identifica el animal que dice Miau", "🐱", "Gato", listOf("Perro", "Gato", "Pájaro"), area = "Lectura", ageCategory = "3-5 años"),
                GameQuestion("3", "¿Con qué vocal empieza Avión?", "✈️", "A", listOf("A", "E", "O"), area = "Escritura", ageCategory = "3-5 años"),
                GameQuestion("4", "Selecciona el sol brillante", "☀️", "Sol", listOf("Sol", "Luna", "Nube"), area = "Comprensión", ageCategory = "3-5 años")
            ),
            "6-8 años" to listOf(
                GameQuestion("1", "Selecciona la palabra correcta", "🍄", "Hongo", listOf("Manzana", "Hongo", "Mango"), area = "Lectura", ageCategory = "6-8 años"),
                GameQuestion("2", "Completa la palabra: G _ T O", "🐱", "A", listOf("A", "E", "I"), area = "Escritura", ageCategory = "6-8 años"),
                GameQuestion("3", "Selecciona la palabra que rima con Estrella", "🌟", "Botella", listOf("Botella", "Casa", "Perro"), area = "Comprensión", ageCategory = "6-8 años"),
                GameQuestion("4", "Forma el nombre de este animal", "🐶", "Perro", listOf("Perro", "Pedro", "Pardo"), area = "Escritura", ageCategory = "6-8 años")
            ),
            "9-17 años" to listOf(
                GameQuestion("1", "Encuentra el antónimo de 'Rápidamente'", "🏃", "Lentamente", listOf("Lentamente", "Fácilmente", "Alegremente"), area = "Comprensión", ageCategory = "9-17 años"),
                GameQuestion("2", "Selecciona la palabra correctamente acentuada", "📖", "Canción", listOf("Canción", "Cancion", "Cáncion"), area = "Escritura", ageCategory = "9-17 años"),
                GameQuestion("3", "Analogía: Sol es a Día como Luna es a...", "🌙", "Noche", listOf("Noche", "Tarde", "Mañana"), area = "Comprensión", ageCategory = "9-17 años"),
                GameQuestion("4", "Identifica la sílaba tónica de 'Teléfono'", "📞", "lé", listOf("te", "lé", "fo"), area = "Lectura", ageCategory = "9-17 años")
            ),
            "18+ años" to listOf(
                GameQuestion("1", "Diferenciación ortográfica: Elija la opción correcta", "📝", "Va a haber una reunión", listOf("Va a haber una reunión", "Va a aver una reunión", "Va haber una reunión"), area = "Escritura", ageCategory = "18+ años"),
                GameQuestion("2", "Identifique el sinónimo de 'Efímero'", "⏳", "Pasajero", listOf("Pasajero", "Eterno", "Fuerte"), area = "Comprensión", ageCategory = "18+ años"),
                GameQuestion("3", "¿Cuál palabra significa 'tener buena suerte'?", "🍀", "Fortuito", listOf("Fortuito", "Adverso", "Incierto"), area = "Lectura", ageCategory = "18+ años"),
                GameQuestion("4", "Seleccione la palabra con prefijo de negación", "🚫", "Incapaz", listOf("Incapaz", "Inteligente", "Ilustre"), area = "Escritura", ageCategory = "18+ años")
            )
        )
    }

    val currentLevels = allQuestionsMap[selectedAgeCategory] ?: allQuestionsMap["6-8 años"]!!

    var currentLevelIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) }
    var isGameCompleted by remember { mutableStateOf(false) }

    val currentQuestion = currentLevels.getOrNull(currentLevelIndex) ?: currentLevels.first()

    PlatformBackground(showBottomGround = true) {
        if (isGameCompleted) {
            // Victory Completion Screen
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .shadow(12.dp, RoundedCornerShape(32.dp)),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("⭐", fontSize = 56.sp)

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "¡Felicidades!",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = KlexiColors.TextDark
                        )

                        Text(
                            text = "Completaste las actividades para $selectedAgeCategory 🎉",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.PurplePrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        KlexiChameleon(
                            size = 160.dp,
                            equippedAccessory = stateManager.equippedAccessory,
                            isCheering = true
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "+40 Puntos Ganados ⭐",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF22C55E)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        KlexiButton(
                            text = "Volver a Jugar 🔄",
                            onClick = {
                                currentLevelIndex = 0
                                selectedOption = null
                                isCorrect = null
                                isGameCompleted = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedButton(
                            onClick = { stateManager.currentScreen = AppScreen.STUDENT_HOME },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(24.dp),
                            border = androidx.compose.foundation.BorderStroke(2.dp, KlexiColors.PurplePrimary)
                        ) {
                            Text("Ir al Inicio 🏠", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = KlexiColors.PurplePrimary)
                        }
                    }
                }
            }
        } else {
            // Active Gameplay Screen
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StarPointsBadge(level = stateManager.currentUser.level, points = stateManager.currentUser.points)

                    // Nivel Counter Badge
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = KlexiColors.PurplePrimary
                    ) {
                        Text(
                            text = "Nivel ${currentLevelIndex + 1} de ${currentLevels.size}",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }

                    IconButton(
                        onClick = { stateManager.currentScreen = AppScreen.STUDENT_HOME },
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(KlexiColors.PurplePrimary)
                    ) {
                        Text("⏸", fontSize = 20.sp, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Age Category Selector Chips
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(listOf("3-5 años", "6-8 años", "9-17 años", "18+ años")) { cat ->
                        val isSel = selectedAgeCategory == cat
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable {
                                    selectedAgeCategory = cat
                                    currentLevelIndex = 0
                                    selectedOption = null
                                    isCorrect = null
                                },
                            color = if (isSel) KlexiColors.PurplePrimary else Color.White,
                            shadowElevation = 2.dp
                        ) {
                            Text(
                                text = cat,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSel) Color.White else KlexiColors.TextDark,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Instruction Speech Bar
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .shadow(4.dp, RoundedCornerShape(20.dp)),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔊", fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = currentQuestion.prompt,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.TextDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Main Question Card with Image Graphic
                Surface(
                    modifier = Modifier
                        .size(160.dp)
                        .shadow(8.dp, RoundedCornerShape(28.dp))
                        .border(3.dp, KlexiColors.CardBorder, RoundedCornerShape(28.dp)),
                    shape = RoundedCornerShape(28.dp),
                    color = Color.White
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(currentQuestion.imageType, fontSize = 90.sp)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Options List
                Column(
                    modifier = Modifier.fillMaxWidth(0.85f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentQuestion.options.forEach { option ->
                        val isThisSelected = selectedOption == option
                        val optionBg = when {
                            isThisSelected && isCorrect == true -> Color(0xFF22C55E)
                            isThisSelected && isCorrect == false -> Color(0xFFEF4444)
                            isThisSelected -> KlexiColors.PurplePrimary
                            else -> KlexiColors.CardBackground
                        }
                        val optionTextColor = if (isThisSelected) Color.White else KlexiColors.TextDark

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .shadow(4.dp, RoundedCornerShape(26.dp))
                                .border(2.dp, KlexiColors.CardBorder, RoundedCornerShape(26.dp))
                                .clickable(enabled = isCorrect != true) {
                                    selectedOption = option
                                    val correct = (option == currentQuestion.correctAnswer)
                                    isCorrect = correct
                                    if (correct) {
                                        stateManager.currentUser = stateManager.currentUser.copy(
                                            points = stateManager.currentUser.points + 10
                                        )
                                    } else {
                                        // Report failure to Therapist!
                                        stateManager.reportStudentFailure(
                                            gameTitle = "$selectedAgeCategory - Nivel ${currentLevelIndex + 1}",
                                            questionPrompt = currentQuestion.prompt,
                                            selectedAnswer = option,
                                            correctAnswer = currentQuestion.correctAnswer,
                                            area = currentQuestion.area
                                        )
                                    }
                                },
                            shape = RoundedCornerShape(26.dp),
                            color = optionBg
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = option,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = optionTextColor
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Bottom Feedback & NEXT Button Row
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 50.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        KlexiChameleon(
                            size = 110.dp,
                            equippedAccessory = stateManager.equippedAccessory,
                            isCheering = isCorrect == true
                        )

                        // If Correct: Show feedback and "Next / Siguiente Nivel ➔" button
                        if (isCorrect == true) {
                            Column(
                                horizontalAlignment = Alignment.End,
                                modifier = Modifier.weight(1f)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = Color(0xFFDCFCE7),
                                    shadowElevation = 2.dp
                                ) {
                                    Text(
                                        text = "¡Correcto! 🎉 +10 pts",
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF15803D),
                                        fontSize = 14.sp
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // NEXT / SIGUIENTE NIVEL BUTTON
                                KlexiButton(
                                    text = if (currentLevelIndex < currentLevels.size - 1) "Siguiente Nivel ➔" else "Finalizar 🏆",
                                    onClick = {
                                        // Unlock accessory corresponding to completed level
                                        stateManager.unlockItemForLevel(currentLevelIndex + 1)

                                        if (currentLevelIndex < currentLevels.size - 1) {
                                            currentLevelIndex++
                                            selectedOption = null
                                            isCorrect = null
                                        } else {
                                            isGameCompleted = true
                                        }
                                    },
                                    containerColor = Color(0xFF22C55E),
                                    modifier = Modifier.fillMaxWidth(0.9f)
                                )
                            }
                        } else if (isCorrect == false) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = Color(0xFFFEE2E2),
                                shadowElevation = 2.dp
                            ) {
                                Text(
                                    text = "¡Inténtalo de nuevo! ⚠️ (Reportado al Terapeuta)",
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB91C1C),
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
