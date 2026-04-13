package com.example.myapplication.contract

import com.example.myapplication.model.Category
import com.example.myapplication.model.Task
/*
* Interface de contrats entre la vue et le presenter
* pour la liste des tâches
*/
class TaskListContract {

    interface View {
        //affichage de liste des tâches
        fun afficherTaches(tasks: List<Task>)
    }

    interface Presenter {
        //Chargement des tâches
        fun chargerTaches()
        //Suppression d'une tâche
        fun supprimerTache(task: Task)
        //Changement du statut de complétion d'une tâche
        fun changerStatut(task: Task)
        //Filtrage des tâches par catégorie
        fun filtrerParCategorie(category: Category)
        //Filtrage des tâches par statut
        fun filtrerParStatut(isDone: Boolean)
        //Filtrage des tâches par catégorie et statut
        fun filtrerParCategorieEtStatut(category: Category?, isDone: Boolean?)
    }
}