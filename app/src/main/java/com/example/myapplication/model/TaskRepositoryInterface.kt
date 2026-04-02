package com.example.myapplication.model
/*
* definition des opreations CRUD (Create, Read, Update, Delete)
* sur la liste des tâches
*/
interface TaskRepositoryInterface {
    //Retourne la liste des tâches
    fun getAll(): List<Task>
    //Ajoute une tâche à la liste
    fun add(task: Task)
    //Met à jour une tâche existante
    fun update(task: Task)
    //Supprime une tâche de la liste
    fun delete(task: Task)
    //Vide la liste des tâches
    fun clear()
}