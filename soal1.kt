package com.example.week6.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import com.example.week6.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.week6.ui.view.viewmodel.pandamartviewmodel

@Composable
fun soal1(){
    Column (modifier = Modifier.background(Color.Gray).fillMaxSize()){
        Row {
            Text("taste the world at your door step!")
            Spacer(modifier = Modifier.width(40.dp))
            Image(painter = painterResource(R.drawable.outline_search_24), contentDescription = "?")
        }
        Row {
            Text("what are you craving?")
            Spacer(modifier = Modifier.width(40.dp))
            Image(painter = painterResource(R.drawable.outline_search_24), contentDescription = "?")
        }
        Row {
            Text("restaurant")
            Spacer(modifier = Modifier.width(40.dp))
            Text("deals")
            Spacer(modifier = Modifier.width(40.dp))
            Text("track order")
        }
        Row {
            Card {
                Column {
                    Text("food delivery")
                    Text("delivery from 99$")
                    Image(painter = painterResource(R.drawable.group_21), contentDescription = "?")
                }
            }
            Spacer(modifier = Modifier.width(40.dp))
            Card {
                Column {
                    Text("pandamart")
                    Text("new users $10 off")
                    Image(painter = painterResource(R.drawable.group_22), contentDescription = "?")
                }
            }
        }
        Text("restaurant available now")
        Image(painter = painterResource(R.drawable._6c291cd055c5f81e78ab7999883f0dc80e3af41), contentDescription = "?")
    }
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun soal1view(){
    soal1()
}