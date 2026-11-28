package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.isVisible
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
            onCheck = { task ->
                presenter.changerStatut(task)
                presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
            },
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
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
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
                if (position == RecyclerView.NO_POSITION) return
                val taskToDelete = adapter.getTaskAt(position)
                adapter.notifyItemChanged(position)
                showDeleteDialog(taskToDelete)
            }
        }

        ItemTouchHelper(swipeHandler).attachToRecyclerView(recycler)
    }
//configuration des boutons de filtre
    private fun setupFilterButtons() {
        val categories = mapOf(
            R.id.filter_work to Category.WORK,
            R.id.filter_personal to Category.PERSONAL,
            R.id.filter_school to Category.SCHOOL,
            R.id.filter_other to Category.OTHER
        )
        val statuses = mapOf(R.id.filter_done to true, R.id.filter_todo to false)
        val all = findViewById<Chip>(R.id.filter_all)

        fun updateFilters() {
            all.isChecked = currentCategory == null && currentStatus == null
            categories.forEach { (id, category) ->
                findViewById<Chip>(id).isChecked = currentCategory == category
            }
            statuses.forEach { (id, status) ->
                findViewById<Chip>(id).isChecked = currentStatus == status
            }
            presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
        }

        all.setOnClickListener {
            currentCategory = null
            currentStatus = null
            updateFilters()
        }
        categories.forEach { (id, category) ->
            findViewById<Chip>(id).setOnClickListener {
                currentCategory = category.takeUnless { it == currentCategory }
                updateFilters()
            }
        }
        statuses.forEach { (id, status) ->
            findViewById<Chip>(id).setOnClickListener {
                currentStatus = status.takeUnless { it == currentStatus }
                updateFilters()
            }
        }
        updateFilters()
    }

    override fun afficherTaches(tasks: List<Task>) {
        adapter.setTasks(tasks)
        findViewById<View>(R.id.emptyState).isVisible = tasks.isEmpty()
        findViewById<TextView>(R.id.emptyStateHint).setText(
            if (currentCategory == null && currentStatus == null) R.string.tasks_empty_first
            else R.string.tasks_empty_filtered
        )
    }

//Mise a jour de l'affichage
    override fun onResume() {
        super.onResume()
        presenter.filtrerParCategorieEtStatut(currentCategory, currentStatus)
    }
}
