package com.example.myapplication.adapter
// Code généré à l’aide de ChatGPT
// Description : aide à la compréhension d’un RecyclerView Adapter pour afficher les tâches


import android.annotation.SuppressLint
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.Priority
import com.example.myapplication.model.Task
/*
 Classe  qui gère l'affichage de la liste des tâches dans le RecyclerView
*/
class TaskAdapter(
    private var tasks: List<Task> = listOf(),
    private val onClick: (Task) -> Unit,
    private val onCheck: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {
/*
Met à jour la liste des tâches et rafraîchit l'affichage
*/
    @SuppressLint("NotifyDataSetChanged")
    fun setTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
/*
 le ViewHolder pour chaque item Task
 */
    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.taskText)
        val check: CheckBox = view.findViewById(R.id.taskCheck)
        val category: TextView = view.findViewById(R.id.taskCategory)
        val deleteBtn: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun getItemCount(): Int = tasks.size
/*
* lie les données d'une tâche aux éléments de l'UI
 */
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.title.text = task.title
        holder.check.isChecked = task.isDone
        val context = holder.itemView.context
        holder.category.text = context.getString(
            R.string.task_metadata, context.getString(task.category.label),
            context.getString(task.priority.label)
        )

        // indicateur de priorité couleur
        when (task.priority) {
            Priority.HIGH -> holder.title.setTextColor(
                ContextCompat.getColor(holder.itemView.context, R.color.priority_high)
            )
            Priority.MEDIUM -> holder.title.setTextColor(
                ContextCompat.getColor(holder.itemView.context, R.color.priority_medium)
            )
            Priority.LOW -> holder.title.setTextColor(
                ContextCompat.getColor(holder.itemView.context, R.color.priority_low)
            )
        }

        // Texte barré si tâche complétée
        holder.title.paintFlags = if (task.isDone) {
            holder.title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }
        //Gestion des clics
        holder.itemView.setOnClickListener { onClick(task) }
        holder.check.setOnClickListener { onCheck(task) }
        holder.deleteBtn.setOnClickListener {
            onDelete(task)
        }

        holder.itemView.setOnLongClickListener {
            onDelete(task)
            true
        }
    }
/*
 retourne la tâche à la position donnée
*/
    fun getTaskAt(position: Int): Task {
        return tasks[position]
    }
}
