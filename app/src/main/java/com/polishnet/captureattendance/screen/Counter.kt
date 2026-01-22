package com.polishnet.captureattendance.screen

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.polishnet.captureattendance.ui.theme.CaptureAttendanceTheme

@Composable
fun Counter() {
    // the structure
    // column
    // all align at the center
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = "Total"
        )
        Text(
            text = count.toString()
        )
        Spacer(modifier = Modifier.height(24.dp))
        // Action
        // When I click on this button,
        // there should be an increment
        Button(
            onClick = {
                Log.e("count", "I clicked --- ${count}")
                count += 1
            }
        ) {
            Text(
                text = "Count"
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        // when I click on this reset
        // it should reset back to zero
        Button(
            onClick = {
                count = 0
            }
        ) {
            Text(
                text = "Reset"
            )
        }
    }
    // the view
    // 1. text with value => Total
    // 2. text [ empty text to display the count]
    // 3. Button count
    // 4. Button reset
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CaptureAttendanceTheme() {
        Counter()
    }
}