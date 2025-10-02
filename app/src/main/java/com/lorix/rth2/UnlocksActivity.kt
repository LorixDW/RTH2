package com.lorix.rth2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import kotlinx.coroutines.launch

class UnlocksActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db: DBHelper = DBHelper(applicationContext)
        val unlocksRepository = LockRepository(db)
        val endingRepository = EndingRepository(db)

        setContent {
            RTH2Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val items = listOf("Разблокировки", "Концовки")
                    val selectedItem = remember{ mutableStateOf(items[0]) }
                    val drawerState = rememberDrawerState(DrawerValue.Closed)
                    val scope = rememberCoroutineScope()
                    ModalNavigationDrawer(
                        drawerContent = {
                            ModalDrawerSheet {
                                for(item in items){
                                    NavigationDrawerItem(
                                        label = { Text(text = item, fontSize = 22.sp)},
                                        selected = (selectedItem.value == item),
                                        onClick = {
                                            scope.launch { drawerState.close() }
                                            selectedItem.value = item
                                        })

                                }
                                NavigationDrawerItem(
                                        label = { Text(text = "Назад", fontSize = 22.sp)},
                                selected = false,
                                onClick = {
                                    val intent = Intent(applicationContext, MainActivity::class.java)
                                    startActivity(intent)
                                })
                            }
                        }, drawerState = drawerState) {
                        Column {
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(0.1f)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .padding(20.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically){
                                MainText(text = selectedItem.value, fontSize = 24.sp)
                                IconButton(onClick = {
                                    scope.launch { drawerState.open() }
                                }) {
                                    Icon(Icons.Filled.Menu, contentDescription = "Back to menu", modifier = Modifier.size(300.dp))
                                }
                            }
                            val rowModifier = Modifier
                                .padding(20.dp, 5.dp)
                                .fillMaxWidth()
                            if(selectedItem.value == items[0]){
                                val unlocksList = unlocksRepository.findAll()
                                LazyColumn(){
                                    items(unlocksList){unlock ->
                                        if(unlock.received){
                                            Box(modifier = rowModifier,) {
                                                Text(text = unlock.name, fontSize = 24.sp)
                                            }
                                        }
                                        else{
                                            Box(modifier = rowModifier) {
                                                Text(text = "Неизвестно", fontSize = 24.sp)
                                            }
                                        }
                                    }
                                }
                            }
                            if(selectedItem.value == items[1]){
                                val endingsList = endingRepository.findAll()
                                val descriptionDialogOpen = remember{ mutableStateOf(false) }
                                val dialogEnding = remember{ mutableStateOf(endingsList[0]) }
                                LazyColumn(){
                                    items(endingsList){ending ->
                                        if(ending.received){
                                            Box(modifier = rowModifier) {
                                                Text(
                                                    text = ending.name,
                                                    fontSize = 24.sp,
                                                    modifier = Modifier.clickable {
                                                        dialogEnding.value = ending
                                                        descriptionDialogOpen.value = true
                                                    })
                                            }
                                        }else{
                                            Box(modifier = rowModifier) {
                                                Text(text = "Неизвестно", fontSize = 24.sp)
                                            }
                                        }
                                    }
                                }
                                if(descriptionDialogOpen.value){
                                    AlertDialog(onDismissRequest = {descriptionDialogOpen.value = false},
                                        confirmButton = {
                                            Button(onClick = {descriptionDialogOpen.value = false},
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = MaterialTheme.colorScheme.secondary
                                                )) {
                                                Text(text = "Ok", fontSize = 24.sp)
                                            }
                                        }, 
                                        title = { Text(text = dialogEnding.value.name, fontSize = 24.sp)},
                                        text = { Text(text = dialogEnding.value.description, fontSize = 24.sp)})
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Prev(){
    Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
        val items = listOf("Разблокировки", "Концовки")
        val selectedItem = remember{ mutableStateOf(items[0]) }
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        ModalNavigationDrawer(
            drawerContent = {
                ModalDrawerSheet {
                    for(item in items){
                        NavigationDrawerItem(
                            label = { Text(text = item, fontSize = 22.sp)},
                            selected = (selectedItem.value == item),
                            onClick = {
                                scope.launch { drawerState.close() }
                                selectedItem.value = item
                            })
                    }
                }
            }) {
            Column {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.1f)
                    .background(MaterialTheme.colorScheme.primary)){
                    Text(text = "Разблокировки", fontSize = 24.sp)
                    Text(text = "Достижения", fontSize = 24.sp)
                    IconButton(onClick = {
                        scope.launch { drawerState.open() }
                    }) {
                        Icon(Icons.Filled.Home, contentDescription = "Back to menu", modifier = Modifier.size(300.dp))
                    }
                }
            }
        }
    }
}
