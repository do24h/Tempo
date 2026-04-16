package com.example.myapplication.contract

import com.example.myapplication.model.Task
import com.example.myapplication.model.Category
import com.example.myapplication.model.Priority
/*
* Definition de l'interface entre la vue et le presentateur
* selon larchitecture MVP
*/
interface AddEditTaskContract {
    interface View {
        //Affichage message d'erreur
        fun afficherErreur(message: String,champ: String)
        //fermeture de l'ecran d'ajout/edit
        fun fermer()
        //Affichage des details de la tache
        fun afficherTask(task: Task)
    }
//Interface du presenter
    interface Presenter {
        fun sauvegarder(
            taskId: String?,
            titre: String,
            description: String,
            categorie: Category?,
            priorite: Priority?
        )
//Charge une tâche existante pour modification
        fun chargerTask(taskId: String)
    }
}