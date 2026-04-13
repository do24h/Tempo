package com.example.myapplication.model
/*
* Dépôt en mémoire pour gérer les tâches.
* Implemente TaskRepositoryInterface
* permet ajoute ,mise a jour , suppression et recuperation des tâches
*/

class TaskRepository : TaskRepositoryInterface {
//Liste stockant les tâches
    private val tasks = mutableListOf<Task>()

    override fun getAll(): List<Task> = tasks.toList()
//retourne de nouvelle tâches  a la liste
    override fun add(task: Task) {
        tasks.add(task)
    }
//Met a jour une tâche existante
    override fun update(task: Task) {
        val index = tasks.indexOfFirst { it.id == task.id }
        if (index != -1) tasks[index] = task
    }
//Supprime une tâche de la liste
    override fun delete(task: Task) {
        tasks.removeIf { it.id == task.id }
    }
//Vide la liste des tâches
    override fun clear() {
        tasks.clear()
    }
}