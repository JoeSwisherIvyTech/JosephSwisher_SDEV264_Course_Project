package com.example.josephswisher_sdev264_courseproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.josephswisher_sdev264_courseproject.R
import com.example.josephswisher_sdev264_courseproject.model.AppUiState
import com.example.josephswisher_sdev264_courseproject.model.BoardSize
import java.util.Calendar

// TODO
@Composable
fun DailyModeScreen(
    modifier: Modifier = Modifier,
    uiState: AppUiState,
    onHelpButtonClicked: () -> Unit,
    onRetryButtonClicked: () -> Unit,
    onTileClicked: (Int, Int) -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Daily challenge #${Calendar.DAY_OF_YEAR}")
        // Buttons for help activity and to retry the daily challenge.
        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            Button(
                onClick = onRetryButtonClicked,
                Modifier.widthIn(min = 80.dp)
            ) {
                Text(stringResource(R.string.retry))
            }
            Button(
                onClick = onHelpButtonClicked,
                Modifier.widthIn(min = 80.dp)
            ) {
                Text(stringResource(R.string.help))
            }
        }
        if (uiState.gameWon) {
            Text("You win! Click 'Retry' to play again.")
        }
        // Display game board using daily challenge settings
        LightsOutGameBoard(
            uiState = uiState,
            onTileClicked =  onTileClicked,
            boardTheme = uiState.boardThemeDaily,
            boardSize = BoardSize.THREEBYTHREE
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DailyModeScreenPreview() {
    DailyModeScreen(
        uiState = AppUiState(),
        onHelpButtonClicked = {},
        onRetryButtonClicked = {},
        onTileClicked = {_, _ -> },
        modifier = Modifier
    )
}