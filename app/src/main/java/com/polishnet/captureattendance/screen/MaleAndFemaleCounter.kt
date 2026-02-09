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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.polishnet.captureattendance.ui.theme.CaptureAttendanceTheme
import com.polishnet.captureattendance.ui.theme.ralewayFontFamily

@Composable
fun MaleAndFemaleCounter() {

    var maleCount by rememberSaveable { mutableStateOf(0) }
    var femaleCount by rememberSaveable { mutableStateOf(0) }
    

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        LocationDropDownMenu()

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
                    text = "Total",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Text(
                    text = "Male",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Text(
                    text = "${maleCount}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = { maleCount ++}
                ) {
                    Text(
                        text = "Count Male",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { maleCount = 0}
                ) {
                    Text(
                        text = "Reset Male Count",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { maleCount --}
                ) {
                    Text(
                        text = " - Minus Male Count",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
            }

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Total",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Text(
                    text = "Female",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Text(
                    text = "$femaleCount",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ralewayFontFamily
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = { femaleCount ++}
                ) {
                    Text(
                        text = "Count Female",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { femaleCount = 0}
                ) {
                    Text(
                        text = "Reset Female Count",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { femaleCount --}
                ) {
                    Text(
                        text = " - Minus Female Count",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = ralewayFontFamily
                    )
                }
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