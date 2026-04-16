package com.example.myapplication.presenter
// Code généré à l’aide de ChatGPT
// Description : aide a la création de tests unitaires pour AddEditTaskPresenter avec FakeRepository et FakeView (validation de la logique MVP)


import com.example.myapplication.contract.AddEditTaskContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Priority
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class AddEditTaskPresenterTest {
    private lateinit var repository: FakeTaskRepository
    private lateinit var view: FakeAddEditTaskView
    private lateinit var presenter: AddEditTaskPresenter

    @Before
    fun setup() {
        //initialisation des objets et du presenter avant chaque test
        repository = FakeTaskRepository()
        view = FakeAddEditTaskView()
        presenter = AddEditTaskPresenter(view, repository)
    }

    @Test
    fun `sauvegarder ajoute une nouvelle tache si taskId est null`() {
        //verifie que la tache est bien sauvegardée et que la vue ferme
        presenter.sauvegarder(
            taskId = null,
            titre = "Nouvelle tache",
            description = "Description",
            categorie = Category.WORK,
            priorite = Priority.HIGH
        )

        val tasks = repository.getAll()
        assertEquals(1, tasks.size)
        assertEquals("Nouvelle tache", tasks[0].title)
        assertTrue(view.fermerAppele)
    }

    @Test
    fun `sauvegarder affiche erreur si titre vide`() {
        //verifie que l'erreur est bien affichée et que la tâche n'est pas sauvegardée
        presenter.sauvegarder(
            taskId = null,
            titre = "",
            description = "Description",
            categorie = Category.WORK,
            priorite = Priority.HIGH
        )

        assertEquals("Le titre ne peut pas être vide", view.erreurAffichee)
        assertFalse(view.fermerAppele)
        assertTrue(repository.getAll().isEmpty())
    }

    @Test
    fun `sauvegarder met a jour une tache existante`() {
        // Vérifie la modification d'une tâche existante
        val task = Task(
            id = "1",
            title = "Ancien titre",
            description = "Ancienne desc",
            category = Category.PERSONAL,
            priority = Priority.LOW,
            isDone = false,
            dateCreation = System.currentTimeMillis()
        )
        repository.add(task)

        presenter.sauvegarder(
            taskId = "1",
            titre = "Titre modifié",
            description = "Desc modifiée",
            categorie = Category.WORK,
            priorite = Priority.HIGH
        )

        val updated = repository.getAll()[0]
        assertEquals("Titre modifié", updated.title)
        assertEquals("Desc modifiée", updated.description)
        assertEquals(Category.WORK, updated.category)
        assertEquals(Priority.HIGH, updated.priority)
        assertTrue(view.fermerAppele)
    }

    @Test
    fun `chargerTask affiche task existante`() {
        // Vérifie que la tâche est bien affichée
        val task = Task(
            id = "1",
            title = "Tache",
            description = "Desc",
            category = Category.WORK,
            priority = Priority.MEDIUM,
            isDone = false,
            dateCreation = System.currentTimeMillis()
        )
        repository.add(task)

        presenter.chargerTask("1")
        assertEquals(task, view.taskAffiche)
    }

    @Test
    fun `chargerTask affiche erreur si task introuvable`() {
        // Vérifie que l'erreur est bien affichée
        presenter.chargerTask("999")
        assertEquals("Tâche introuvable", view.erreurAffichee)
    }
    // Classes factices pour simuler le repository et la vue

    class FakeTaskRepository : TaskRepositoryInterface {
        private val tasks = mutableListOf<Task>()
        override fun add(task: Task) { tasks.add(task) }
        override fun update(task: Task) {
            val index = tasks.indexOfFirst { it.id == task.id }
            if (index != -1) tasks[index] = task
        }
        override fun getAll(): List<Task> = tasks.toList()
        override fun delete(task: Task) { tasks.removeIf { it.id == task.id } }
        override fun clear() { tasks.clear() }
    }

    class FakeAddEditTaskView : AddEditTaskContract.View {
        var fermerAppele = false
        var erreurAffichee: String? = null
        var taskAffiche: Task? = null

        override fun fermer() { fermerAppele = true }
        override fun afficherErreur(message: String?, string: String) { erreurAffichee = message }
        override fun afficherTask(task: Task) { taskAffiche = task }
    }

}