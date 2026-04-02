package com.example.myapplication.presenter

import com.example.myapplication.contract.TaskListContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
/*
* Presenter pour la liste des tâches
* gere la logique entre la vue(TaskActivity) et le depôt de tâches
*/
class TaskListPresenter(
    private val view: TaskListContract.View,
    private val repo: TaskRepositoryInterface
) : TaskListContract.Presenter {
//charge les tâches
    override fun chargerTaches() {
        view.afficherTaches(repo.getAll())
    }
//Supprime une tâche et recharge la liste
    override fun supprimerTache(task: Task) {
        repo.delete(task)
        chargerTaches()
    }
//change le statut de complétion d'une tâche et recharge la liste
    override fun changerStatut(task: Task) {
        task.isDone = !task.isDone
        repo.update(task)
        chargerTaches()
    }
//filtrage des tâches par catégorie
    override fun filtrerParCategorie(category: Category) {
        filtrerParCategorieEtStatut(category, null)
    }
//filtrage des tâches par statut
    override fun filtrerParStatut(isDone: Boolean) {
        filtrerParCategorieEtStatut(null, isDone)
    }
//filtrage des tâches par catégorie et statut
    fun filtrerParCategorieEtStatut(category: Category?, isDone: Boolean?) {
        var filtered = repo.getAll()
        category?.let { filtered = filtered.filter { it.category == category } }
        isDone?.let { filtered = filtered.filter { it.isDone == isDone } }
        view.afficherTaches(filtered)
    }
}