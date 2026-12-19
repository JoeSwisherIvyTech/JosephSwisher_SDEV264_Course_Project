package com.example.josephswisher_sdev264_courseproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.josephswisher_sdev264_courseproject.model.BoardTheme
import com.example.josephswisher_sdev264_courseproject.model.AppUiState

// TODO
@Composable
fun PreferencesScreen(
    uiState: AppUiState,
    themes: List<BoardTheme>,
    onThemeButtonClicked: (BoardTheme) -> Unit,
    modifier: Modifier = Modifier,
    onDailyThemeButtonClicked: (BoardTheme) -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Select theme for Infinite Mode. Current theme:")
        Text("${uiState.boardTheme}")
        Row() {
            themes.forEach { item ->
                val onClick = {
                    onThemeButtonClicked(item)
                }
                Button(onClick = onClick) {
                    Text(item.name)
                }
            }
        }
        Text("Select theme for Daily Mode. Current theme:")
        Text("${uiState.boardThemeDaily}")
        Row() {
            themes.forEach { item ->
                val onClick = {
                    onDailyThemeButtonClicked(item)
                }
                Button(onClick = onClick) {
                    Text(item.name)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreferencesScreenPreview() {
    PreferencesScreen(
        themes = BoardTheme.entries,
        onThemeButtonClicked = {},
        onDailyThemeButtonClicked = {},
        uiState = AppUiState(),
        modifier = Modifier)
}