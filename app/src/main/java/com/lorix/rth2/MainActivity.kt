package com.lorix.rth2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.repositories.ActionRepository
import com.lorix.rth2.data.repositories.EndingRepository
import com.lorix.rth2.data.repositories.LevelRepository
import com.lorix.rth2.data.repositories.LockRepository
import com.lorix.rth2.data.repositories.StageRepository
import com.lorix.rth2.ui.theme.RTH2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RTH2Theme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    Column(){
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.35f)
                            .padding(20.dp), contentAlignment = Alignment.BottomCenter){
                            Text(text = "Road To The Home II", fontSize = 48.sp, lineHeight = 58.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                        }
                        Column(modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(),
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.CenterHorizontally){
                            val buttonModifier = Modifier
                                .fillMaxWidth(0.8f)
                                .height(100.dp)
                            Button(onClick = {
                                val intent = Intent(applicationContext, LevelActivity::class.java)
                                intent.putExtra("stage", 1)
                                startActivity(intent)
                            }, buttonModifier,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                )) {
                                MenuText("Начать")
                            }
                            Button(onClick = {
                                val intent = Intent(applicationContext, UnlocksActivity::class.java)
                                startActivity(intent)
                            }, buttonModifier,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                )) {
                                MenuText("Достижения")
                            }
                            Button(onClick = {
                                val intent = Intent(applicationContext, AboutActivity::class.java)
                                startActivity(intent)
                            }, buttonModifier,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                )) {
                                MenuText("Об игре")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MenuText(name: String, modifier: Modifier = Modifier) {
    Text(text = name,
        modifier = modifier,
        fontSize = 34.sp
        )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RTH2Theme {
        Surface (modifier = Modifier.fillMaxSize()) {
            Column(){
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.35f)
                    .padding(20.dp), contentAlignment = Alignment.BottomCenter){
                    Text(text = "Road To The Home II", fontSize = 48.sp, lineHeight = 58.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.ExtraBold)
                }
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally){
                    val buttonModifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(100.dp)
                    Button(onClick = {}, buttonModifier) {
                        MenuText("Начать")
                    }
                    Button(onClick = {}, buttonModifier) {
                        MenuText("Достижения")
                    }
                    Button(onClick = {}, buttonModifier) {
                        MenuText("Об игре")
                    }
                }
            }
        }
    }
}