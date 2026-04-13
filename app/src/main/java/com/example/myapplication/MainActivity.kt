package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.TaskAdapter
import com.example.myapplication.app.TodoApplication
import com.example.myapplication.contract.TaskListContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
import com.example.myapplication.presenter.TaskListPresenter
import com.example.myapplication.view.AddEditTaskActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.chip.Chip
/*
* Activité principale qui affiche la liste des tâches
* implemente TaskListContract.View pour les mises a jour  du presentateur
*/
class MainActivity : AppCompatActivity(), TaskListContract.View {

    private lateinit var presenter: TaskListPresenter
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: TaskAdapter
    private lateinit var repository: TaskRepositoryInterface
    private lateinit var fab: FloatingActionButton
    private var lastWasEmpty = false
//sauvegarde des filtres
    private var currentCategory: Category? = null
    private var currentStatus: Boolean? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//recuperation du depot depuis lapplication
        repository = (application as TodoApplication).repository
        presenter = TaskListPresenter(this, repository)

        recycler = findViewById(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = TaskAdapter(
            listOf(),
            onClick = { task ->
                //ouvrage de l'ecran d'ajout/edit avec l'id de la tache
                val intent = Intent(this, AddEditTaskActivity::class.java)
                intent.putExtra("taskId", task.id)
                startActivity(intent)
            },
            onCheck = { task -> presenter.changerStatut(task) },
            onDelete = { task -> showDeleteDialog(task) }
        )
        recycler.adapter = adapter

        setupSwipeToDelete()
//configuration du FloatingActionButton pour ajouter une nouvelle tâche
        fab = findViewById(R.id.fab)
        fab.setOnClickListener {
            startActivity(Intent(this, AddEditTaskActivity::class.java))
        }

        setupFilterButtons()
        presenter.chargerTaches()
    }
//affiche une boite de dialogue de confirmation pour supprimer une tâche
private fun showDeleteDialog(task: Task) {
    AlertDialog.Builder(
        this,
        com.google.android.material.R.style.ThemeOverlay_Material3_MaterialAlertDialog
    )
        .setTitle("Supprimer")
        .setMessage("Voulez-vous supprimer cette tâche ?")
        .setPositiveButton("Oui") { _, _ ->
            presenter.supprimerTache(task)
        }
        .setNegativeButton("Non") { dialog, _ ->
            dialog.dismiss()
        }
        .setCancelable(false)
        .show()
}
//supression des tâches sur le swipe
    private fun setupSwipeToDelete() {
        val swipeHandler = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                val taskToDelete = adapter.getTaskAt(position)
                showDeleteDialog(taskToDelete)
            }
        }

        ItemTouchHelper(swipeHandler).attachToRecyclerView(recycler)
    }
//configuration des boutons de filtre
    private fun setupFilterButtons() {

        findViewById<Chip>(R.id.filter_all).setOnClickListener {
            currentCategory = null
            currentStatus = null
            presenter.filtrerParCategorieEtStatut(null, null)
        }

        findViewById<Chip>(R.id.filter_work).setOnClickListener {
            currentCategory = Category.WORK
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }

        findViewById<Chip>(R.id.filter_personal).setOnClickListener {
            currentCategory = Category.PERSONAL
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }

        findViewById<Chip>(R.id.filter_school).setOnClickListener {
            currentCategory = Category.SCHOOL
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }

        findViewById<Chip>(R.id.filter_done).setOnClickListener {
            currentStatus = true
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }

        findViewById<Chip>(R.id.filter_todo).setOnClickListener {
            currentStatus = false
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }
    }
//Mise a jour de la liste des tâches
    //message s'affiche une seule fois si la liste est vide
override fun afficherTaches(tasks: List<Task>) {
    adapter.setTasks(tasks)

    if (tasks.isEmpty()) {
        if (!lastWasEmpty) {
            Toast.makeText(this, "Aucune tâche trouvée", Toast.LENGTH_SHORT).show()
        }
        lastWasEmpty = true
    } else {
        lastWasEmpty = false
    }
}
//Mise a jour de l'affichage
    override fun onResume() {
        super.onResume()
        presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
    }
}