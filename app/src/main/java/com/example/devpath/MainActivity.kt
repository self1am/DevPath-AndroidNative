package com.example.devpath

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.devpath.data.QuizData
import com.example.devpath.data.ResourcesData
import com.example.devpath.data.RolesData
import com.example.devpath.data.ScorePreferences
import com.example.devpath.ui.components.DevPathNavigationBar
import com.example.devpath.ui.components.LocalNavAnimatedVisibilityScope
import com.example.devpath.ui.components.LocalSharedTransitionScope
import com.example.devpath.ui.components.TopLevelTab
import com.example.devpath.ui.screens.CareersScreen
import com.example.devpath.ui.screens.HomeScreen
import com.example.devpath.ui.screens.QuizResultScreen
import com.example.devpath.ui.screens.QuizScreen
import com.example.devpath.ui.screens.ResourcesScreen
import com.example.devpath.ui.screens.RoleDetailScreen
import com.example.devpath.ui.screens.WelcomeScreen
import com.example.devpath.ui.theme.DevPathTheme

/** The app's only Activity. Every screen is a composable shown inside it. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Draw behind the status and navigation bars; screens add padding where needed.
        enableEdgeToEdge()
        // setContent replaces XML layouts: everything inside is Jetpack Compose UI.
        setContent {
            DevPathTheme {
                DevPathApp()
            }
        }
    }
}

/** Every screen has a "route": a string address, like a URL on a website. */
object Routes {
    const val WELCOME = "welcome"
    val HOME = TopLevelTab.Home.route
    val CAREERS = TopLevelTab.Careers.route
    val RESOURCES = TopLevelTab.Resources.route
    val QUIZ = TopLevelTab.Quiz.route
    const val ROLE_DETAIL = "role/{roleId}"
    const val QUIZ_RESULT = "result/{score}/{total}"

    fun roleDetail(roleId: String) = "role/$roleId"
    fun quizResult(score: Int, total: Int) = "result/$score/$total"
}

@Composable
fun DevPathApp() {
    val context = LocalContext.current
    val prefs = remember { ScorePreferences(context) }

    // Read saved progress as Compose state: when DataStore changes, the dashboard recomposes.
    val bestScore by prefs.bestScore.collectAsStateWithLifecycle(initialValue = 0)
    val exploredRoleIds by prefs.exploredRoleIds.collectAsStateWithLifecycle(initialValue = emptySet())

    // The NavController remembers which screen we're on and the back stack.
    val navController = rememberNavController()
    val currentEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentEntry?.destination?.route
    val selectedTab = tabForRoute(currentRoute)

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = selectedTab != null,
                enter = slideInVertically { it },
                exit = slideOutVertically { it },
            ) {
                DevPathNavigationBar(
                    selectedTab = selectedTab,
                    onTabSelected = { tab -> navController.openTab(tab, alreadySelected = tab == selectedTab) },
                )
            }
        },
    ) { innerPadding ->
        val bottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding())

        // SharedTransitionLayout makes shared element transitions possible for everything inside it.
        SharedTransitionLayout {
            CompositionLocalProvider(LocalSharedTransitionScope provides this) {
                NavHost(
                    navController = navController,
                    startDestination = Routes.WELCOME,
                    modifier = Modifier
                        .padding(bottomPadding)
                        .consumeWindowInsets(bottomPadding),
                    enterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { it / 10 } },
                    exitTransition = { fadeOut(tween(200)) },
                    popEnterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { -it / 10 } },
                    popExitTransition = { fadeOut(tween(200)) + slideOutHorizontally(tween(300)) { it / 10 } },
                ) {
                    // Each composable(route) { } block is one screen in the navigation graph.
                    composable(Routes.WELCOME) {
                        WelcomeScreen(
                            onGetStarted = {
                                navController.navigate(Routes.HOME) {
                                    // Remove Welcome so the Back button doesn't return to it.
                                    popUpTo(Routes.WELCOME) { inclusive = true }
                                }
                            },
                        )
                    }

                    composable(Routes.HOME) {
                        HomeScreen(
                            bestScore = bestScore,
                            totalQuestions = QuizData.questions.size,
                            rolesExplored = exploredRoleIds.count { id -> RolesData.findRole(id) != null },
                            totalRoles = RolesData.roles.size,
                            onOpenCareers = { navController.openTab(TopLevelTab.Careers) },
                            onOpenResources = { navController.openTab(TopLevelTab.Resources) },
                            onOpenQuiz = { navController.openTab(TopLevelTab.Quiz) },
                        )
                    }

                    composable(Routes.CAREERS) {
                        // Give the screen this destination's animation scope for shared elements.
                        CompositionLocalProvider(LocalNavAnimatedVisibilityScope provides this) {
                            CareersScreen(
                                roles = RolesData.roles,
                                onRoleClick = { role -> navController.navigate(Routes.roleDetail(role.id)) },
                            )
                        }
                    }

                    composable(
                        route = Routes.ROLE_DETAIL,
                        arguments = listOf(navArgument("roleId") { type = NavType.StringType }),
                    ) { entry ->
                        val role = RolesData.findRole(entry.arguments?.getString("roleId"))
                        if (role != null) {
                            // LaunchedEffect runs a coroutine once when this screen opens.
                            LaunchedEffect(role.id) { prefs.markRoleExplored(role.id) }
                            CompositionLocalProvider(LocalNavAnimatedVisibilityScope provides this) {
                                RoleDetailScreen(role = role, onBack = { navController.popBackStack() })
                            }
                        }
                    }

                    composable(Routes.RESOURCES) {
                        ResourcesScreen(resources = ResourcesData.resources)
                    }

                    composable(Routes.QUIZ) {
                        // viewModel() inside QuizScreen is tied to this navigation entry,
                        // so it survives rotation and is cleared when the quiz is closed.
                        QuizScreen(
                            onFinished = { score, total ->
                                navController.navigate(Routes.quizResult(score, total)) {
                                    popUpTo(Routes.QUIZ) { inclusive = true }
                                }
                            },
                        )
                    }

                    composable(
                        route = Routes.QUIZ_RESULT,
                        arguments = listOf(
                            navArgument("score") { type = NavType.IntType },
                            navArgument("total") { type = NavType.IntType },
                        ),
                    ) { entry ->
                        val score = entry.arguments?.getInt("score") ?: 0
                        val total = entry.arguments?.getInt("total") ?: QuizData.questions.size

                        var isNewBest by rememberSaveable { mutableStateOf(false) }
                        LaunchedEffect(score) {
                            if (prefs.saveBestScore(score)) isNewBest = true
                        }

                        QuizResultScreen(
                            score = score,
                            total = total,
                            isNewBest = isNewBest,
                            onRetry = {
                                navController.navigate(Routes.QUIZ) { popUpTo(Routes.HOME) }
                            },
                            onBackToHome = { navController.popBackStack(Routes.HOME, inclusive = false) },
                        )
                    }
                }
            }
        }
    }
}

/** Which bottom-bar tab should be highlighted for a route (null = hide the bar). */
private fun tabForRoute(route: String?): TopLevelTab? = when (route) {
    Routes.HOME -> TopLevelTab.Home
    Routes.CAREERS, Routes.ROLE_DETAIL -> TopLevelTab.Careers
    Routes.RESOURCES -> TopLevelTab.Resources
    Routes.QUIZ -> TopLevelTab.Quiz
    else -> null
}

/** Standard bottom-navigation behaviour: one copy of each tab, and each tab keeps its state. */
private fun NavHostController.openTab(tab: TopLevelTab, alreadySelected: Boolean = false) {
    if (alreadySelected) {
        // Tapping the current tab again returns to the top of that tab.
        popBackStack(tab.route, inclusive = false)
        return
    }
    navigate(tab.route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
