package com.melodyx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Pink = Color(0xFFE85D9E)
private val Pale = Color(0xFFFFF1F7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MelodyXApp() }
    }
}

@Composable
fun MelodyXApp() {
    var name by remember { mutableStateOf("") }
    var entered by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Home") }
    val songs = listOf("Hindi Hits", "English Favourites", "Punjabi Beats", "Old Is Gold")
    MaterialTheme(colorScheme = lightColorScheme(primary = Pink, background = Pale)) {
        Surface(Modifier.fillMaxSize(), color = Pale) {
            if (!entered) {
                Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text("💗", fontSize = 76.sp)
                    Text("MelodyX", fontSize = 38.sp, fontWeight = FontWeight.Bold, color = Pink)
                    Text("Your music, your mood", color = Color.DarkGray)
                    Spacer(Modifier.height(28.dp))
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Your name") }, singleLine = true)
                    Spacer(Modifier.height(14.dp))
                    Button(onClick = { entered = true }, enabled = name.isNotBlank()) { Text("Continue") }
                    Text("Demo entry screen", color = Color.Gray, fontSize = 12.sp)
                }
            } else {
                Column(Modifier.fillMaxSize().padding(18.dp)) {
                    Text("💗 MelodyX", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Pink)
                    Text("Hello, $name", color = Color.DarkGray)
                    Spacer(Modifier.height(18.dp))
                    OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(), leadingIcon = { Icon(Icons.Default.Search, null) }, placeholder = { Text("Search music") }, singleLine = true)
                    Spacer(Modifier.height(18.dp))
                    Text("Explore music", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    LazyColumn(Modifier.weight(1f)) {
                        items(songs.filter { it.contains(query, true) }) { song ->
                            Row(Modifier.fillMaxWidth().padding(vertical = 7.dp).background(Color.White, RoundedCornerShape(16.dp)).clickable { selected = song }.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.MusicNote, null, tint = Pink)
                                Spacer(Modifier.width(12.dp))
                                Text(song, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        listOf("Home", "Search", "Library").forEach { tab -> Text(tab, color = if (selected == tab) Pink else Color.Gray, modifier = Modifier.clickable { selected = tab }.padding(8.dp)) }
                    }
                    Text("Selected: $selected", color = Pink)
                    Text("Add your own licensed audio files in a future build.", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}
