package com.example.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.IqroHomeScreen
import com.example.ui.screens.IqroLessonScreen
import com.example.ui.screens.IqroQuizScreen
import com.example.ui.screens.IqroWritingScreen
import com.example.ui.viewmodel.IqroViewModel

object AppRoutes {
  const val HOME = "home"
  const val WRITING = "writing"
  const val QUIZ = "quiz"
  const val JILID_DETAIL = "jilid/{jilidNumber}"

  fun jilidDetail(jilidNumber: Int) = "jilid/$jilidNumber"
}

private data class TopTabItem(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val topTabs =
  listOf(
    TopTabItem(
      route = AppRoutes.HOME,
      label = "Iqro",
      selectedIcon = Icons.Rounded.AutoStories,
      unselectedIcon = Icons.Outlined.AutoStories,
      testTag = "nav_tab_iqro",
    ),
    TopTabItem(
      route = AppRoutes.WRITING,
      label = "Tulis",
      selectedIcon = Icons.Rounded.Edit,
      unselectedIcon = Icons.Outlined.Edit,
      testTag = "nav_tab_tulis",
    ),
    TopTabItem(
      route = AppRoutes.QUIZ,
      label = "Latihan",
      selectedIcon = Icons.Rounded.EmojiEvents,
      unselectedIcon = Icons.Outlined.EmojiEvents,
      testTag = "nav_tab_latihan",
    ),
  )

@Composable
fun IqroApp(viewModel: IqroViewModel) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route

  val homeUiState by viewModel.homeUiState.collectAsStateWithLifecycle()
  val preferences by viewModel.preferences.collectAsStateWithLifecycle()
  val audioState by viewModel.audioState.collectAsStateWithLifecycle()
  val progressMap by viewModel.progressMap.collectAsStateWithLifecycle()
  val quizStats by viewModel.quizStats.collectAsStateWithLifecycle()
  val tracingTarget by viewModel.tracingTarget.collectAsStateWithLifecycle()

  LaunchedEffect(Unit) { viewModel.playLaunchGreetingIfNeeded() }

  val isTopLevelRoute = currentRoute in topTabs.map { it.route }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      containerColor = MaterialTheme.colorScheme.background,
      bottomBar = {
        if (isTopLevelRoute && !useNavigationRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
          ) {
            topTabs.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationBarItem(
                selected = selected,
                onClick = {
                  if (currentRoute != tab.route) {
                    navController.navigate(tab.route) {
                      popUpTo(AppRoutes.HOME) { saveState = true }
                      launchSingleTop = true
                      restoreState = true
                    }
                  }
                },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  ),
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = tab.label,
                  )
                },
                label = { Text(tab.label) },
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier =
          Modifier.fillMaxSize()
            .background(
              Brush.verticalGradient(
                colors =
                  listOf(
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                    MaterialTheme.colorScheme.background,
                    MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.25f),
                  )
              )
            )
            .padding(innerPadding)
      ) {
        if (isTopLevelRoute && useNavigationRail) {
          NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
            topTabs.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationRailItem(
                selected = selected,
                onClick = {
                  if (currentRoute != tab.route) {
                    navController.navigate(tab.route) {
                      popUpTo(AppRoutes.HOME) { saveState = true }
                      launchSingleTop = true
                      restoreState = true
                    }
                  }
                },
                colors =
                  NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  ),
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = tab.label,
                  )
                },
                label = { Text(tab.label) },
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = AppRoutes.HOME,
          modifier = Modifier.weight(1f).fillMaxSize(),
        ) {
          composable(AppRoutes.HOME) {
            IqroHomeScreen(
              uiState = homeUiState,
              showColorCoding = preferences.showColorCoding,
              onJilidClick = { jilidNum ->
                navController.navigate(AppRoutes.jilidDetail(jilidNum))
              },
              onPlayHijaiyahDemo = { letter ->
                viewModel.speakDemo(
                  arabic = "${letter.fathah}، ${letter.kasrah}، ${letter.dammah}",
                  phonetic = "${letter.fathahLatin}, ${letter.kasrahLatin}, ${letter.dammahLatin}",
                )
              },
              onTraceHijaiyahClick = { letter ->
                viewModel.stopAudio()
                viewModel.setTracingFromLetter(letter, 0)
                navController.navigate(AppRoutes.WRITING) {
                  popUpTo(AppRoutes.HOME) { saveState = true }
                  launchSingleTop = true
                }
              },
              onPlayGreeting = viewModel::playElhasiqGreeting,
            )
          }

          composable(AppRoutes.WRITING) {
            IqroWritingScreen(
              externalTarget = tracingTarget,
              showColorCoding = preferences.showColorCoding,
              onSpeakDemo = viewModel::speakDemo,
            )
          }

          composable(AppRoutes.QUIZ) {
            IqroQuizScreen(
              completedLessons = homeUiState.completedLessonsCount,
              totalLessons = homeUiState.totalLessonsCount,
              totalStars = homeUiState.totalStars,
              quizStats = quizStats,
              allTiles = viewModel.getAllQuizTiles(),
              showColorCoding = preferences.showColorCoding,
              onSpeakDemo = viewModel::speakDemo,
              onRecordQuizSuccess = viewModel::recordQuizSuccess,
            )
          }

          composable(
            route = AppRoutes.JILID_DETAIL,
            arguments = listOf(navArgument("jilidNumber") { type = NavType.IntType }),
          ) { backStackEntry ->
            val jilidNumber = backStackEntry.arguments?.getInt("jilidNumber") ?: 1
            LaunchedEffect(jilidNumber) {
              viewModel.markJilidOpened(jilidNumber)
              viewModel.playElhasiqGreeting()
            }

            val jilid = viewModel.getJilid(jilidNumber)
            IqroLessonScreen(
              jilid = jilid,
              preferences = preferences,
              audioState = audioState,
              progressMap = progressMap,
              onBackClick = {
                viewModel.stopAudio()
                navController.popBackStack()
              },
              onPlayTile = viewModel::playTile,
              onPlaySequence = { lesson -> viewModel.playLessonSequence(lesson) },
              onStopAudio = viewModel::stopAudio,
              onClearAudioStatus = viewModel::clearAudioStatus,
              onToggleLessonCompleted = viewModel::toggleLessonCompleted,
              onCycleFontLevel = viewModel::cycleFontLevel,
              onToggleLatin = viewModel::toggleShowLatin,
              onToggleColorCoding = viewModel::toggleShowColorCoding,
              onCycleSpeed = viewModel::cyclePlaybackSpeed,
              onTraceTileClick = { tile ->
                viewModel.stopAudio()
                viewModel.setTracingFromTile(tile)
                navController.navigate(AppRoutes.WRITING) {
                  popUpTo(AppRoutes.HOME) { saveState = true }
                  launchSingleTop = true
                }
              },
            )
          }
        }
      }
    }
  }
}
