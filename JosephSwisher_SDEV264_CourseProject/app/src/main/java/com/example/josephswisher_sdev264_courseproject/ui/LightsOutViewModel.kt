package com.example.josephswisher_sdev264_courseproject.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.josephswisher_sdev264_courseproject.LightsOutApplication
import com.example.josephswisher_sdev264_courseproject.data.UserPreferencesRepository
import com.example.josephswisher_sdev264_courseproject.model.AppUiState
import com.example.josephswisher_sdev264_courseproject.model.BoardSize
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.ranges.rangeTo

class LightsOutViewModel(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()
    init {
        viewModelScope.launch {
            userPreferencesRepository.userPreferencesFlow.collect { preferences ->
                _uiState.update { currentState ->
                    currentState.copy(
                        boardTheme = preferences.infiniteModeTheme,
                        boardThemeDaily = preferences.dailyModeTheme
                    )
                }
            }
        }
    }

    fun updateBoardSize(boardSize: BoardSize) {
        _uiState.update { currentState ->
            currentState.copy(
                boardSize = boardSize,
                gridSize = when (boardSize) {
                    BoardSize.THREEBYTHREE -> 3
                    BoardSize.FIVEBYFIVE -> 5
                    BoardSize.SEVENBYSEVEN -> 7
                })
        }
    }

    fun updateBoardTheme(boardTheme: BoardTheme) {
        viewModelScope.launch {
            userPreferencesRepository.saveInfiniteModeTheme(boardTheme.name)
        }
    }

    fun updateBoardThemeDaily(boardThemeDaily: BoardTheme) {
        viewModelScope.launch {
            userPreferencesRepository.saveDailyModeTheme(boardThemeDaily.name)
        }
    }

    fun generateNewBoard(
        seed: Int = (1..1000000).random(),
        gridSize: Int
    ) {
        val seededRandom = Random(seed)
        val newBoard = MutableList(gridSize) { MutableList(gridSize) { seededRandom.nextBoolean() } }
        Log.d("new board", newBoard.toString())
        _uiState.update { currentState ->
            currentState.copy(
                boardState = newBoard,
                gameWon = false,
                movesTaken = 0
            )
        }
    }

    fun clickTile(clickedX: Int, clickedY: Int) {
        if (!uiState.value.gameWon) {
            _uiState.update { currentState ->
                currentState.copy(
                    boardState = currentState.boardState.mapIndexed { x, row ->
                        row.mapIndexed { y, lightOn ->
                            when {
                                x == clickedX && y == clickedY -> !lightOn  // change current light
                                x == clickedX - 1 && y == clickedY -> !lightOn  // left of current
                                x == clickedX + 1 && y == clickedY -> !lightOn  // right of current
                                x == clickedX && y == clickedY - 1 -> !lightOn  // below current
                                x == clickedX && y == clickedY + 1 -> !lightOn  // above current
                                else -> lightOn
                            }
                        }
                    },
                    movesTaken = currentState.movesTaken + 1
                )
            }
            checkWin()
        }
    }

    fun checkWin() {
        _uiState.update { currentState ->
            currentState.copy(
                // If there is no trues in any of the boardState, the user has won
                gameWon = !currentState.boardState.any { it.contains(true) }
            )
        }
//        gameWon = !(currentState.boardState.any { it.contains(true) })
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as LightsOutApplication)
                LightsOutViewModel(application.userPreferencesRepository)
            }
        }
    }
}