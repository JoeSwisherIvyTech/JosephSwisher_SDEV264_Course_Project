package com.example.josephswisher_sdev264_courseproject.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// TODO
@Composable
fun HelpScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        Text("Lights Out game instructions:")
        Text("    Pressing a panel toggles its state between on and off, " +
                "as well as the surrounding panels directly above, below, left, and right" +
                " of the panel.")
        Text("Your goal is to turn off all of the lights. Good luck!")
        Text("   Infinite mode allows you to play as many levels as you want, " +
                "and allows you to change the size of the board from three options. "
        )
        Text(
            "Daily mode is a daily challenge that all users get for that day. " +
            "Share your score with your friends and compete for the most efficient solve!"
        )
        Text("Preferences instructions:")
        Text("The preferences for this app simply change the color of the tiles. " +
                "You can set the colors for both infinite mode and daily mode individually."
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HelpScreenPreview() {
    HelpScreen()
}