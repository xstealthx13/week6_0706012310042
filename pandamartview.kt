package com.example.week6.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import com.example.week6.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.week6.ui.view.viewmodel.fooddeliveryViewmodel
import java.nio.file.WatchEvent
@ExperimentalMaterial3Api
@Composable
fun pandamartview(){
    Column (modifier = Modifier.background(Color.Gray)){
        Row (modifier = Modifier.background(Color.Magenta)){
            Image(painter = painterResource(R.drawable.outline_arrow_back_ios_new_24), contentDescription = "?")
            Spacer(modifier = Modifier.width(20.dp))
            Text("vegetables", color = Color.White)
            Spacer(modifier = Modifier.width(20.dp))
            Image(painter = painterResource(R.drawable.baseline_shopping_cart_24), contentDescription = "?")
        }
        Text("find your favorite vegetables")
        Row {
            Image(painter = painterResource(R.drawable.outline_search_24), contentDescription = "?")
            Spacer(modifier = Modifier.width(10.dp))
            Text("search for vegetables")
        }
        Row {
            Text("featured products")
            Spacer(modifier = Modifier.width(50.dp))
            Text("view more")
        }
        Column {
            Row {
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._34602436bf5d80d9b44d264b81647e006dd74ec), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable.a92debe4995aba9410f35a3fbaa104adc2a8a0f9), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
            }
            Row {
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._a087b50bdce6279eee31780533f3443f595dff7), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
                Card {
                    Column {
                        Image(painter = painterResource(R.drawable._7ed4ca90202299aabeb5ef33ad7a92d66ec530f), contentDescription = "?")
                        Text("$")
                        Text("$", color = Color.Magenta)
                    }
                }
            }
        }
        Image(painter = painterResource(R.drawable._3ce81b227e955ca1a2ebef66188dbfd672174f6), contentDescription = "?")
    }
}