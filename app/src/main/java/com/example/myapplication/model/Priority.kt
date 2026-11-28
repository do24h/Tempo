package com.example.myapplication.model

import com.example.myapplication.R
/*
* enum qui represente les différentes priorités de tâches
*/
enum class Priority(val label: Int) {
    HIGH(R.string.priority_high_label),
    MEDIUM(R.string.priority_medium_label),
    LOW(R.string.priority_low_label)
}
