package com.example.week6.ui.view.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.week6.ui.model.food

class fooddeliveryViewmodel: ViewModel(){
var makanan = mutableListOf(
    food("zinger burger",2),
    food("roll paratha",3),
    food("tomato soup",2),
    food("long burger",5),
    food("creamy biscuit",5)
)

}