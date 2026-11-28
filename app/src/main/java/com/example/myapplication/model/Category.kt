package com.example.myapplication.model

import com.example.myapplication.R
/*
* enum qui represente les différentes catégories de tâches
*/
enum class Category(val label: Int) {
    WORK(R.string.filter_work),
    PERSONAL(R.string.filter_personal),
    SCHOOL(R.string.filter_school),
    OTHER(R.string.filter_other)
}
