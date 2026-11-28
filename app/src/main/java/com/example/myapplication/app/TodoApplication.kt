package com.example.myapplication.app

import android.app.Application
import com.example.myapplication.model.TaskRepository
import com.example.myapplication.model.TaskRepositoryInterface
/*
Class qui permet d'initialiser le repository
il fornit un acces global au TaskRepository
*/
class TodoApplication : Application(){
//Repository global  gérer les tâches
    val repository: TaskRepositoryInterface by lazy { TaskRepository(getSharedPreferences("tempo_tasks", MODE_PRIVATE)) }

    companion object {
        //Instance de l'application
        lateinit var instance: TodoApplication
            private set
    }
//Methode appelée au lancement de l'application
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}