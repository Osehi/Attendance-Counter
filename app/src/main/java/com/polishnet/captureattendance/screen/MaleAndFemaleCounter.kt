package com.polishnet.captureattendance.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
fun MaleAndFemaleCounter() {

    var maleCount by remember { mutableStateOf(0) }
    var femaleCount by remember { mutableStateOf(0) }

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Total"
                )
                Text(
                    text = "Male"
                )
                Text(
                    text = "Display Count"
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = "Count"
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = "Reset"
                    )
                }
            }

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Total"
                )
                Text(
                    text = "Female"
                )
                Text(
                    text = "Display Count"
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = "Count"
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = "Reset"
                    )
                }
            }


        }
        

    }


@Preview(showBackground = true)
@Composable
fun MaleAndFemaleCounterPreview() {
    CaptureAttendanceTheme() {
        MaleAndFemaleCounter()
    }
}