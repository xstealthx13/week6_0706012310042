package com.example.week6.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import com.example.week6.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.week6.ui.view.viewmodel.fooddeliveryViewmodel
import java.nio.file.WatchEvent

@ExperimentalMaterial3Api
@Composable
fun fooddelivery(){
    Column (modifier = Modifier.background(Color.Gray)){
        Row {
            Text("find your favorite food")
            Image(painter = painterResource(R.drawable._f1851bb417fc47de5302aef3b90942d38e703e1), contentDescription = "?")
        }
        Row (modifier = Modifier.background(Color.Magenta)){
            Image(painter = painterResource(R.drawable.outline_search_24), contentDescription = "?")
            Text("search for food", color = Color.White)
            Image(painter = painterResource(R.drawable.outline_filter_alt_24), contentDescription = "?")
            Row {
                Image(painter = painterResource(R.drawable.outline_notifications_24), contentDescription = "?")
            }
        }
        Card {
            Row {
                Column {
                    Text("special deal for september")
                    Button(onClick = {}) {
                        Text("buy now")
                    }
                }
                Image(painter = painterResource(R.drawable._32735e0948cf9e24d765957e7abf066f2620539), contentDescription = "?")
            }
        }
        Row {
            Text("popular menu")
            Text("visit more")
        }
        var scrol = rememberScrollState()
        Column(modifier = Modifier.verticalScroll(scrol)) {
            Row {
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._633fa8051c8b6a875c46b0bf3809d84560fdca7), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._34602436bf5d80d9b44d264b81647e006dd74ec), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
            }
            Row {
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._633fa8051c8b6a875c46b0bf3809d84560fdca7), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._34602436bf5d80d9b44d264b81647e006dd74ec), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
            }
            Row {
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._633fa8051c8b6a875c46b0bf3809d84560fdca7), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._34602436bf5d80d9b44d264b81647e006dd74ec), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
            }
        }
        }
    }