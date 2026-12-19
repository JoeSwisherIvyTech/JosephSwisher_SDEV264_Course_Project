package com.example.josephswisher_sdev264_courseproject.ui

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.josephswisher_sdev264_courseproject.R
import com.example.josephswisher_sdev264_courseproject.model.AppUiState
import com.example.josephswisher_sdev264_courseproject.model.BoardSize
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme

@Composable
fun InfiniteModeScreen(
    uiState: AppUiState,
    onNewBoardClicked: () -> Unit,
    onHelpButtonClicked: () -> Unit,
    onTileClicked: (Int, Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Buttons to start new game and to launch help activity.
        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            Button(onClick = onNewBoardClicked,
                Modifier.widthIn(min = 80.dp)
            ) {
                Text(stringResource(R.string.new_board))
            }
            Button(
                onClick = onHelpButtonClicked,
                Modifier.widthIn(min = 80.dp)
            ) {
                Text(stringResource(R.string.help))
            }
        }
        if (uiState.gameWon) {
            Text("You win! Click 'New Board' to play again.")
        }
        // Display board using user preferences
        LightsOutGameBoard(
            uiState = uiState,
            onTileClicked =  onTileClicked,
            boardTheme = uiState.boardTheme,
            boardSize = uiState.boardSize
        )
    }
}

@Preview(showBackground = true)
@Composable
fun InfiniteModeScreenPreview() {
    InfiniteModeScreen(
        uiState = AppUiState(),
        onNewBoardClicked = {},
        onHelpButtonClicked = {},
        onTileClicked = {_, _ -> },
        modifier = Modifier
    )
}