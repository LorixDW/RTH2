package com.lorix.rth2.ui.theme

import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun MainText(text: String, modifier: Modifier = Modifier, align: TextAlign? = null, fontSize: TextUnit = 24.sp){
    Text(text = text, fontSize = fontSize, modifier = modifier, textAlign = align)
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    MainText("Hello component")
}
