package com.example.myapplication.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.R
import com.example.myapplication.app.TodoApplication
import com.example.myapplication.contract.AddEditTaskContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Priority
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
import com.example.myapplication.presenter.AddEditTaskPresenter
import com.google.android.material.textfield.TextInputLayout

class AddEditTaskActivity : AppCompatActivity(), AddEditTaskContract.View {

    private lateinit var presenter: AddEditTaskPresenter
    private lateinit var repository: TaskRepositoryInterface

    private lateinit var titre: EditText
    private lateinit var description: EditText
    private lateinit var spinnerCategory: AutoCompleteTextView
    private lateinit var spinnerPriority: AutoCompleteTextView
    private lateinit var btnSave: Button

    private var taskId: String? = null
    private lateinit var tilTitre: TextInputLayout
    private lateinit var tilDescription: TextInputLayout
    private lateinit var tilCategory: TextInputLayout
    private lateinit var tilPriority: TextInputLayout


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_task)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val safeArea = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            val margin = resources.getDimensionPixelSize(R.dimen.form_margin)
            view.setPadding(
                safeArea.left + margin, safeArea.top + margin,
                safeArea.right + margin, safeArea.bottom + margin
            )
            insets
        }

        tilTitre = findViewById(R.id.tilTitre)
        tilDescription = findViewById(R.id.tilDescription)
// Récupère le repository global depuis l’application pour respecter l’architecture MVP
        repository = (application as TodoApplication).repository
        // Initialise le Presenter avec la vue et le repository
        tilCategory = findViewById(R.id.tilCategory)
        tilPriority = findViewById(R.id.tilPriority)

        presenter = AddEditTaskPresenter(this, repository)

        titre = findViewById(R.id.titre)
        description = findViewById(R.id.description)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerPriority = findViewById(R.id.spinnerPriority)
        btnSave = findViewById(R.id.btnSave)

        // Adapter Category
        val adapterCategory = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            Category.entries.map { getString(it.label) }
        )
        spinnerCategory.setAdapter(adapterCategory)

        // Adapter Priority
        val adapterPriority = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            Priority.entries.map { getString(it.label) }
        )
        spinnerPriority.setAdapter(adapterPriority)

        taskId = intent.getStringExtra("taskId")
        taskId?.let {
            findViewById<TextView>(R.id.formTitle).setText(R.string.edit_task)
            presenter.chargerTask(it)
        }

        btnSave.setOnClickListener {
            val selectedCategory = Category.entries
                .find { getString(it.label) == spinnerCategory.text.toString() }

            val selectedPriority = Priority.entries
                .find { getString(it.label) == spinnerPriority.text.toString() }
            presenter.sauvegarder(
                taskId,
                titre.text.toString(),
                description.text.toString(),
                selectedCategory,
                selectedPriority
            )
        }

        val btnCancel = findViewById<Button>(R.id.btnCancel)
        btnCancel.setOnClickListener {
            fermer()
        }
    }

    override fun afficherTask(task: Task) {
        titre.setText(task.title)
        description.setText(task.description)
        spinnerCategory.setText(getString(task.category.label), false)
        spinnerPriority.setText(getString(task.priority.label), false)
    }

    override fun afficherErreur(message: String,champ: String) {
        tilTitre.error = null
        tilDescription.error = null
        tilCategory.error = null
        tilPriority.error = null

        tilTitre.isErrorEnabled = false
        tilDescription.isErrorEnabled = false
        tilCategory.isErrorEnabled = false
        tilPriority.isErrorEnabled = false

        when (champ) {
            "titre" -> {
                tilTitre.isErrorEnabled = true
                tilTitre.error = message
            }

            "description" -> {
                tilDescription.isErrorEnabled = true
                tilDescription.error = message
            }

            "categorie" -> {
                tilCategory.isErrorEnabled = true
                tilCategory.error = message
            }

            "priorite" -> {
                tilPriority.isErrorEnabled = true
                tilPriority.error = message
            }

            "general" -> {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun fermer() {
        finish()
    }
}
