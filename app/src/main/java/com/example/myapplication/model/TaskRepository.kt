package com.example.myapplication.model

import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

class TaskRepository(private val preferences: SharedPreferences) : TaskRepositoryInterface {
    private val tasks = loadTasks()

    override fun getAll(): List<Task> = tasks.toList()

    override fun add(task: Task) {
        tasks.add(task)
        saveTasks()
    }

    override fun update(task: Task) {
        val index = tasks.indexOfFirst { it.id == task.id }
        if (index != -1) {
            tasks[index] = task
            saveTasks()
        }
    }

    override fun delete(task: Task) {
        if (tasks.removeAll { it.id == task.id }) saveTasks()
    }

    override fun clear() {
        tasks.clear()
        saveTasks()
    }

    private fun loadTasks(): MutableList<Task> {
        val saved = JSONArray(preferences.getString("tasks", "[]") ?: "[]")
        return MutableList(saved.length()) { index ->
            val item = saved.getJSONObject(index)
            Task(
                id = item.getString("id"),
                title = item.getString("title"),
                description = item.getString("description"),
                category = Category.valueOf(item.getString("category")),
                priority = Priority.valueOf(item.getString("priority")),
                isDone = item.getBoolean("isDone"),
                dateCreation = item.getLong("dateCreation")
            )
        }
    }

    private fun saveTasks() {
        val saved = JSONArray()
        tasks.forEach { task ->
            saved.put(
                JSONObject()
                    .put("id", task.id)
                    .put("title", task.title)
                    .put("description", task.description)
                    .put("category", task.category.name)
                    .put("priority", task.priority.name)
                    .put("isDone", task.isDone)
                    .put("dateCreation", task.dateCreation)
            )
        }
        preferences.edit().putString("tasks", saved.toString()).apply()
    }
}
