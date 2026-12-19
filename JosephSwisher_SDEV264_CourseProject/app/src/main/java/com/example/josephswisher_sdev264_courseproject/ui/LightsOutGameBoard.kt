package com.example.josephswisher_sdev264_courseproject.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.josephswisher_sdev264_courseproject.model.AppUiState
import com.example.josephswisher_sdev264_courseproject.model.BoardSize
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme

// Generate Game Board based on BoardSize and Theme
@Composable
fun LightsOutGameBoard(
        uiState: AppUiState,
        onTileClicked: (Int, Int) -> Unit,
        boardTheme: BoardTheme,
        boardSize: BoardSize
    ) {
    val gridSize = when (boardSize) {
        BoardSize.THREEBYTHREE -> 3
        BoardSize.FIVEBYFIVE -> 5
        BoardSize.SEVENBYSEVEN -> 7
    }
    val buttonColor = when (boardTheme) {
        BoardTheme.YELLOW -> Color.Yellow
        BoardTheme.BLUE -> Color.Blue
        BoardTheme.GREEN -> Color.Green
        BoardTheme.PURPLE -> Color.Magenta
    }
    repeat(gridSize) { x ->
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            repeat(gridSize) { y ->
                Column() {
                    Button(onClick = { onTileClicked(x, y) },
                        modifier = Modifier
                            .width(40.dp)
                            .border(width = 5.dp,
                                color = Color.Black,
                                shape = RoundedCornerShape(100)
                            ),
                        colors = ButtonDefaults.buttonColors(containerColor =
                            when (uiState.boardState[x][y]) {
                                true -> buttonColor
                                false -> Color.Black
                            }
                        )
                    ) { }
                }
            }
        }
    }
    Text("Moves taken: ${uiState.movesTaken}")
}