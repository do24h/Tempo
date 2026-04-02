package com.example.myapplication.presenter

import com.example.myapplication.contract.AddEditTaskContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Priority
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
import java.util.UUID
/*
* Presenter pour la gestion des tâches
* gere la logique entre la vue et le depôt de tâches
*/
class AddEditTaskPresenter(
    private val view: AddEditTaskContract.View,
    private val repository: TaskRepositoryInterface
) : AddEditTaskContract.Presenter {
//Sauvegarde une tâche ou met à jour une existante
    override fun sauvegarder(
        taskId: String?,
        titre: String,
        description: String,
        categorie: Category,
        priorite: Priority
    ) {
        if (titre.isBlank()) {
            view.afficherErreur("Le titre ne peut pas être vide")
            return
        }

        if (taskId == null) {
            //création d'une nouvelle tâche
            val task = Task(
                id = UUID.randomUUID().toString(),
                title = titre,
                description = description,
                category = categorie,
                priority = priorite,
                isDone = false,
                dateCreation = System.currentTimeMillis()
            )
            repository.add(task)
        } else {
            //Mise à jour d'une tâche existante
            val existing = repository.getAll().find { it.id == taskId }
            existing?.let {
                it.title = titre
                it.description = description
                it.category = categorie
                it.priority = priorite
                repository.update(it)
            }
        }
        view.fermer()
    }
//charge une tâche existante pour laffichage
    override fun chargerTask(taskId: String) {
        val task = repository.getAll().find { it.id == taskId }
        if (task != null) {
            view.afficherTask(task)
        } else {
            view.afficherErreur("Tâche introuvable")
        }
    }
}