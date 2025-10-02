package com.lorix.rth2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Action
import com.lorix.rth2.data.models.ActionType
import com.lorix.rth2.data.models.Level
import com.lorix.rth2.data.models.Stage
import com.lorix.rth2.data.repositories.ActionRepository
import com.lorix.rth2.data.repositories.EndingRepository
import com.lorix.rth2.data.repositories.LevelRepository
import com.lorix.rth2.data.repositories.LockRepository
import com.lorix.rth2.data.repositories.StageRepository
import com.lorix.rth2.ui.theme.MainText
import com.lorix.rth2.ui.theme.RTH2Theme

class LevelActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = DBHelper(applicationContext)
        val actionRepository = ActionRepository(db)
        val endingRepository = EndingRepository(db)
        val levelRepository = LevelRepository(db)
        val lockRepository = LockRepository(db)
        val stageRepository = StageRepository(db)


        setContent {
            val localContent = LocalContext.current
            val intent = (localContent as LevelActivity).intent
            val stage: Stage = stageRepository.findByID(intent.getIntExtra("stage", 1))
            val level: Level = levelRepository.chooseByStage(stage)
            val actions: ArrayList<Action> = actionRepository.findByLevel(level)
            RTH2Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column {
                        Row(modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.1f)
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(20.dp, 0.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            MainText("Уровень ${stage.code}")
                            IconButton(onClick = {
                                val menuIntent = Intent(applicationContext, MainActivity::class.java)
                                finish()
                                startActivity(menuIntent)
                            }) {
                                Icon(Icons.Filled.Home, contentDescription = "Back to Menu", Modifier.size(100.dp))
                            }
                        }
                        Box(modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.4f)
                            .padding(20.dp, 0.dp),
                            contentAlignment = Alignment.Center) {
                            MainText(text = level.description, align = TextAlign.Center)
                        }
                        Column(modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.CenterHorizontally) {
                            val openActionDialog = remember { mutableStateOf(false) }
                            val openEndingDialog = remember { mutableStateOf(false) }
                            val dialogAction = remember {
                                val action: Action = actionRepository.findByID(1)
                                mutableStateOf(action)
                            }
                            for(action in actions){
                                if(action.lock){
                                    Button(onClick = {
                                        if(action.description == null){
                                            action.nextStage?.let {
                                                action.unlock?.let {
                                                    lockRepository.setReceived(it)
                                                }
                                                val levelIntent = Intent(applicationContext, LevelActivity::class.java)
                                                levelIntent.putExtra("stage", it.id)
                                                finish()
                                                startActivity(levelIntent)
                                            }
                                            action.ending?.let {
                                                dialogAction.value = action
                                                openEndingDialog.value = true
                                            }
                                        }
                                        else {
                                            dialogAction.value = action
                                            openActionDialog.value = true
                                        }
                                    },
                                        modifier = Modifier
                                            .fillMaxWidth(0.8f)
                                            .height(100.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.secondary
                                        )) {
                                        Text(action.name, fontSize = 24.sp)
                                    }
                                }
                                else{
                                    Button(onClick = {},modifier = Modifier
                                        .fillMaxWidth(0.8f)
                                        .height(100.dp), colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primaryContainer
                                    )) {
                                        MainText("Заблокировано")
                                    }
                                }
                            }
                            if(openActionDialog.value) {
                                fun next(){
                                    dialogAction.value.unlock?.let{
                                        lockRepository.setReceived(it)
                                    }
                                    dialogAction.value.nextStage?.let {
                                        val levelIntent = Intent(applicationContext, LevelActivity::class.java)
                                        levelIntent.putExtra("stage", it.id)
                                        finish()
                                        startActivity(levelIntent)
                                    }
                                    dialogAction.value.ending?.let {
                                        openEndingDialog.value = true
                                    }
                                    openActionDialog.value = false
                                }
                                AlertDialog(onDismissRequest = {
                                    next()
                                }, confirmButton = {
                                    Button(onClick = { next() },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.secondary
                                        )) {
                                        MainText("ок")
                                    }
                                }, title = {
                                    MainText(text = "Результат действия")
                                }, text = {
                                    dialogAction.value.description?.let {
                                        var text: String = it
                                        dialogAction.value.unlock?.let {
                                            if(it.received){
                                                text += "\n\n* \"${it.name}\" уже получено"
                                            }
                                            else{
                                                text += "\n\n* \"${it.name}\" разблокировано"
                                            }
                                        }
                                        MainText(text = text, fontSize = 18.sp)
                                    }
                                })
                            }
                            if(openEndingDialog.value){
                                fun next(){
                                    dialogAction.value.ending?.let {
                                        endingRepository.setReceived(it)
                                    }
                                    dialogAction.value.unlock?.let {
                                        lockRepository.setReceived(it)
                                    }
                                    openEndingDialog.value = false
                                    val menuIntent = Intent(applicationContext, MainActivity::class.java)
                                    finish()
                                    startActivity(menuIntent)
                                }
                                AlertDialog(onDismissRequest = {
                                    next()
                                }, confirmButton = {
                                    Button(onClick = {next()},
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.secondary
                                        )) {
                                        MainText(text = "ok")
                                    }
                                },title = {
                                    dialogAction.value.ending?.let {
                                        MainText(text = it.name)
                                    }
                                }, text = {
                                    dialogAction.value.ending?.let {
                                        MainText(text = it.description, fontSize = 18.sp)
                                    }
                                })
                            }
                        }
                    }
                }

            }
        }
    }
}
