package com.polishnet.captureattendance.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.polishnet.captureattendance.ui.theme.ralewayFontFamily

@Composable
fun LocationDropDownMenu() {

    var expanded by rememberSaveable { mutableStateOf(false) }

    val meniItemData = listOf<String>("Count Location", "Left Column", "Middle Column", "Right Column", "Ministers' Column", "EPOP Column", "Tables")

    var countLocation by rememberSaveable { mutableStateOf(meniItemData[0]) }

    Box(
        modifier = Modifier.padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Row(
            modifier = Modifier.clickable{
                expanded = !expanded
            }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
            )
         {
             Text(
                 "$countLocation",
                 fontSize = 24.sp,
                 fontWeight = FontWeight.ExtraBold,
                 fontFamily = ralewayFontFamily
                 )
             Icon(Icons.Default.ArrowDropDown, contentDescription = "Count Location")

             DropdownMenu(
                 expanded = expanded,
                 onDismissRequest = { expanded = false}
             ) {
                 meniItemData.forEach { option ->
                     DropdownMenuItem(
                         text = { Text(option) },
                         onClick = {
                             countLocation = option
                             expanded = false
                         }
                     )
                 }
             }
    }

    }

}