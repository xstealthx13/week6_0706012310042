package com.example.week6.ui.view.viewmodel

import androidx.lifecycle.ViewModel
import com.example.week6.ui.model.food

class pandamartviewmodel: ViewModel() {
    var sayuran = mutableListOf(
        food("fresh peach",9),
        food("avocado",7),
        food("pineapple",5),
        food("fresh broccoli",3)
    )
}