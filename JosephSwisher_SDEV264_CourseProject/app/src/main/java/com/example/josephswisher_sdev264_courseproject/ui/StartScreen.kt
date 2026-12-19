package com.example.josephswisher_sdev264_courseproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedToggleButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.josephswisher_sdev264_courseproject.R
import com.example.josephswisher_sdev264_courseproject.model.AppUiState
import com.example.josephswisher_sdev264_courseproject.model.BoardSize

@Composable
fun StartScreen(
    onInfiniteModeButtonClicked: () -> Unit,
    onDailyModeButtonClicked: () -> Unit,
    onPreferencesButtonClicked: () -> Unit,
    onHelpButtonClicked: () -> Unit,
    onBoardSizeButtonClicked: (BoardSize) -> Unit,
    uiState: AppUiState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Column (
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Lights Out by Joseph Swisher")
            Text("SDEV264 - Section 00F")
        }
        Button(
            onClick = onInfiniteModeButtonClicked,
            Modifier.widthIn(min = 250.dp)
        ) {
            Text(stringResource(R.string.infinite_mode))
        }
        SingleChoiceSegmentedButtonRow {
            BoardSize.entries.forEachIndexed { index, boardSize ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = BoardSize.entries.size
                    ),
                    onClick = {onBoardSizeButtonClicked(boardSize)},
                    selected = boardSize == uiState.boardSize,
                    label = { Text(boardSize.name, fontSize = 10.sp) }
                )
            }
        }
        Button(
            onClick = onDailyModeButtonClicked,
            Modifier.widthIn(min = 250.dp)
        ) {
            Text(stringResource(R.string.daily_mode))
        }
        Button(
            onClick = onPreferencesButtonClicked,
            Modifier.widthIn(min = 250.dp)
        ) {
            Text(stringResource(R.string.preferences))
        }
        Button(
            onClick = onHelpButtonClicked,
            Modifier.widthIn(min = 250.dp)
        ) {
            Text(stringResource(R.string.help))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StartScreenPreview() {
    StartScreen(
        onInfiniteModeButtonClicked = {},
        onDailyModeButtonClicked = {},
        onPreferencesButtonClicked = {},
        onHelpButtonClicked = {},
        onBoardSizeButtonClicked = {},
        uiState = AppUiState(),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    )
}