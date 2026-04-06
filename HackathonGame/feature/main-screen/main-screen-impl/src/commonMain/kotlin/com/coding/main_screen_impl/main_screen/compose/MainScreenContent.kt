package com.coding.main_screen_impl.main_screen.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.coding.main_screen_impl.data.dto.PrizeDto
import com.coding.main_screen_impl.main_screen.compose.components.ActionButtons
import com.coding.main_screen_impl.main_screen.compose.components.AppDimens
import com.coding.main_screen_impl.main_screen.compose.components.DrawerMenu
import com.coding.main_screen_impl.main_screen.compose.components.MainTopBar
import com.coding.main_screen_impl.main_screen.compose.components.PetInfo
import com.coding.main_screen_impl.main_screen.compose.components.PrizeItem


// ---------- MainScreenContent ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenContent(
    petName: String,
    status: String,
    progress: Float = 0.6f,
    dailyTasks: List<Pair<String, Boolean>> = emptyList(),
    dailyPrizes: List<PrizeDto> = emptyList(),
    onCourseClick: () -> Unit = {},
    onPrizesClick: () -> Unit = {},
    onRewardsClick: () -> Unit = {},
    onDailyTaskComplete: (Int) -> Unit = {},
) {
    var menuVisible by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    var showPrizesSheet by remember { mutableStateOf(false) }
    var showDailyTasksSheet by remember { mutableStateOf(false) }

    // Вызываем onPrizesClick, чтобы показать sheet
    if (showPrizesSheet) {
        onPrizesClick()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient( // линейный градиент
                    colors = listOf(Color(0xFF1919EF), Color(0xFF8694E4)),
                )
            )
    ) {
        // TopBar
        MainTopBar {
            menuVisible = !menuVisible
        }

        // Drawer под TopAppBar
        AnimatedVisibility(visible = menuVisible) {
            DrawerMenu { item ->
                menuVisible = false
                when (item) {
                    "Игры" -> onCourseClick()
                    "Награды" -> onRewardsClick()
                    "Ежедневные задания" -> showDailyTasksSheet = true
                    else -> Unit
                }
            }
        }

        // Контент
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(AppDimens.Padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PetInfo(petName, status, progress)
            ActionButtons(
                onCourseClick = onCourseClick,
                onPrizesClick = { showPrizesSheet = true }
            )
        }

        // Modal Bottom Sheet для призов
        if (showPrizesSheet) {
            ModalBottomSheet(
                onDismissRequest = { showPrizesSheet = false },
                sheetState = sheetState,
                containerColor = Color.Transparent,
                contentColor = Color(0xFF1919EF),
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                dragHandle = null
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFF58FFFF), Color.White)
                            ),
                            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Ежедневные призы", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(12.dp))

                        val prizesToRender = if (dailyPrizes.isNotEmpty()) {
                            dailyPrizes
                        } else {
                            listOf(
                                PrizeDto(description = "Кэшбэк 5% на все покупки", title = "Кэшбэк", type = "mock"),
                                PrizeDto(description = "Промокод на скидку 10%", title = "Промокод", type = "mock"),
                                PrizeDto(description = "Брендированная кепка с логотипом", title = "Кепка", type = "mock"),
                            )
                        }

                        prizesToRender.forEach { prize ->
                            PrizeItem(prize.title, prize.description)
                        }
                    }
                }
            }
        }

        // Modal Bottom Sheet: Ежедневные задания (из state)
        if (showDailyTasksSheet) {
            ModalBottomSheet(
                onDismissRequest = { showDailyTasksSheet = false },
                sheetState = sheetState,
                containerColor = Color.Transparent,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                dragHandle = null
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFF1919EF), Color(0xFF8694E4))
                            ),
                            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                        )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text("Ежедневные задания", style = MaterialTheme.typography.titleMedium, color = Color.White)
                        Spacer(Modifier.height(12.dp))

                        val tasksToRender = if (dailyTasks.isNotEmpty()) dailyTasks else listOf(
                            "Зайти в приложение" to true,
                            "Пройти 1 викторину" to false,
                            "Прочитать 1 статью теории" to false,
                            "Поделиться приложением" to false
                        )

                        tasksToRender.forEachIndexed { index, (title, done) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (done) Color(0xFF6088E4) else Color(0xFFBDCEFA))
                                    .clickable(enabled = !done) { onDailyTaskComplete(index) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                val statusText = if (done) "Выполнено" else "Выполнить"
                                val statusColor = if (done) Color(0xFFBEE3FF) else Color(0xFF1919EF)
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (done) Color.White else Color(0xFF1919EF),
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = statusText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = statusColor
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
