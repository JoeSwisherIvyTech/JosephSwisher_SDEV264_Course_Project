package com.example.josephswisher_sdev264_courseproject

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme
import com.example.josephswisher_sdev264_courseproject.ui.DailyModeScreen
import com.example.josephswisher_sdev264_courseproject.ui.HelpScreen
import com.example.josephswisher_sdev264_courseproject.ui.InfiniteModeScreen
import com.example.josephswisher_sdev264_courseproject.ui.LightsOutViewModel
import com.example.josephswisher_sdev264_courseproject.ui.PreferencesScreen
import com.example.josephswisher_sdev264_courseproject.ui.StartScreen
import java.util.Calendar

enum class LightsOutScreen(@StringRes val title: Int) {
    Start(title = R.string.start_screen),
    Infinite(title = R.string.infinite_mode),
    Daily(title = R.string.daily_mode),
    Preferences(title = R.string.preferences),
    Help(title = R.string.help)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightsOutAppBar(
    currentScreen: LightsOutScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(stringResource(currentScreen.title)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        painter = painterResource(R.drawable.outline_arrow_back_24),
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

@Composable
fun LightsOutApp(
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = LightsOutScreen.valueOf(
        backStackEntry?.destination?.route ?: LightsOutScreen.Start.name
    )
    val viewModel: LightsOutViewModel = viewModel(factory = LightsOutViewModel.Factory)

    Scaffold(
        topBar = {
            LightsOutAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()

        // Set up NavHost
        NavHost(
            navController = navController,
            startDestination = LightsOutScreen.Start.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = LightsOutScreen.Start.name) {
                StartScreen(
                    onInfiniteModeButtonClicked = {
                        viewModel.generateNewBoard(gridSize = uiState.gridSize)
                        navController.navigate(LightsOutScreen.Infinite.name)
                    },
                    onDailyModeButtonClicked = {
                        viewModel.generateNewBoard(seed = Calendar.DAY_OF_YEAR, gridSize = 3)
                        navController.navigate(LightsOutScreen.Daily.name) },
                    onPreferencesButtonClicked = { navController.navigate(LightsOutScreen.Preferences.name) },
                    onHelpButtonClicked = { navController.navigate(LightsOutScreen.Help.name) },
                    onBoardSizeButtonClicked = { viewModel.updateBoardSize(it) },
                    uiState = uiState,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = LightsOutScreen.Infinite.name) {
                InfiniteModeScreen(
                    uiState = uiState,
                    onTileClicked = viewModel::clickTile,
                    onHelpButtonClicked = {navController.navigate(LightsOutScreen.Help.name)},
                    onNewBoardClicked = { viewModel.generateNewBoard(gridSize = uiState.gridSize) },
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = LightsOutScreen.Daily.name) {
                DailyModeScreen(
                    uiState = uiState,
                    onRetryButtonClicked = { viewModel.generateNewBoard(seed = Calendar.DAY_OF_YEAR, gridSize = 3) },
                    onHelpButtonClicked = {navController.navigate(LightsOutScreen.Help.name)},
                    onTileClicked = viewModel::clickTile,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = LightsOutScreen.Preferences.name) {
                PreferencesScreen(
                    uiState = uiState,
                    onThemeButtonClicked = { viewModel.updateBoardTheme(it) },
                    onDailyThemeButtonClicked = {viewModel.updateBoardThemeDaily(it)},
                    themes = BoardTheme.entries,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = LightsOutScreen.Help.name) {
                HelpScreen(
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}