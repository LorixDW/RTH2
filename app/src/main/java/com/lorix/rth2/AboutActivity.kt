package com.lorix.rth2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.repositories.EndingRepository
import com.lorix.rth2.data.repositories.LockRepository
import com.lorix.rth2.ui.theme.MainText
import com.lorix.rth2.ui.theme.RTH2Theme

class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = DBHelper(applicationContext)
        val endingRepository = EndingRepository(db)
        val lockRepository = LockRepository(db)
        setContent {
            RTH2Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val dialogOpen = remember { mutableStateOf(false) }
                    val dialogMessage = remember { mutableStateOf("") }
                    Column {
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.1f)
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(20.dp, 0.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Об игре", fontSize = 24.sp)
                            IconButton(onClick = {
                                val menuIntent = Intent(applicationContext, MainActivity::class.java)
                                finish()
                                startActivity(menuIntent)
                            }) {
                                Icon(Icons.Filled.Home, contentDescription = "Back to Menu", Modifier.size(100.dp))
                            }
                        }
                        Box(modifier = Modifier.padding(20.dp, 10.dp)){
                            MainText(text = "Игра создана в рамках проекта дисциплины \"Разработка мобильных приложений\" Каргапольцевым Станиславом Владимировичем. Кнопки ниже сбрасывают прогресс, использовать только при необходимости")

                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()) {
                            Button(onClick = {
                                lockRepository.clear()
                                dialogMessage.value = "Разблокировки сброшены"
                                dialogOpen.value = true
                            },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                ), modifier = Modifier.padding(0.dp, 10.dp)) {
                                MainText(text = "Сброс разблокировок")
                            }
                            Button(onClick = {
                                endingRepository.clear()
                                dialogMessage.value = "Концовки сброшены"
                                dialogOpen.value = true
                            },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                ), modifier = Modifier.padding(0.dp, 10.dp)) {
                                MainText(text = "Сброс концовок")
                            }
                            Button(onClick = {
                                db.recreateDB()
                                dialogMessage.value = "База данных сброшена"
                                dialogOpen.value = true
                            },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                ), modifier = Modifier.padding(0.dp, 10.dp)) {
                                MainText(text = "Сброс БД")
                            }
                        }
                        if (dialogOpen.value){
                            AlertDialog(
                                onDismissRequest = { dialogOpen.value = false },
                                confirmButton = {
                                    Button(onClick = {dialogOpen.value = false},
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.secondary
                                        )) {
                                        MainText(text = "ok", fontSize = 24.sp)
                                    }
                                },
                                title = { MainText(text = "Оповещение", fontSize = 24.sp) },
                                text = { MainText(text = dialogMessage.value, fontSize = 24.sp,) },
                            )
                        }
                    }
                }
            }
        }
    }
}
