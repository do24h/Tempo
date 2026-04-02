package com.example.myapplication.presenter

import com.example.myapplication.contract.TaskListContract
import com.example.myapplication.model.Category
import com.example.myapplication.model.Priority
import com.example.myapplication.model.Task
import com.example.myapplication.model.TaskRepositoryInterface
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class TaskListPresenterTest {


        private lateinit var repository: FakeTaskRepository
        private lateinit var view: FakeListView
        private lateinit var presenter: TaskListPresenter

        @Before
        fun setup() {
            //initialisation des objets et du presenter avant chaque test
            repository = FakeTaskRepository()
            view = FakeListView()
            presenter = TaskListPresenter(view, repository)
            //pre-remplissage du depot avec 3 taches

            repository.add(Task("1", "Tâche A", "Desc", Category.WORK, Priority.HIGH, false, 0L))
            repository.add(Task("2", "Tâche B", "Desc", Category.PERSONAL, Priority.LOW, true, 0L))
            repository.add(Task("3", "Tâche C", "Desc", Category.WORK, Priority.MEDIUM, true, 0L))
        }

        @Test
        fun `chargerTaches doit afficher toutes les taches du depot`() {
            //verifie que la liste des taches est bien remplie
            presenter.chargerTaches()

            assertEquals(3, view.tachesAffichees?.size)
        }

        @Test
        fun `supprimerTache doit retirer la tache et rafraichir la liste`() {
            //verifie que la tache est bien supprimée et que la liste est bien mise a jour
            val taskToDelete = repository.getAll()[0]
            presenter.supprimerTache(taskToDelete)

            assertEquals(2, repository.getAll().size)
            assertEquals(2, view.tachesAffichees?.size)
            assertFalse(repository.getAll().contains(taskToDelete))
        }

        @Test
        fun `changerStatut doit inverser le statut isDone`() {
            //verifie que le statut est bien inverse
            val task = repository.getAll()[0]
            presenter.changerStatut(task)

            assertTrue(task.isDone)
            assertEquals(3, view.tachesAffichees?.size)
        }

        @Test
        fun `filtrerParCategorie doit retourner uniquement les taches de la bonne categorie`() {
            //verifie que la liste des taches est bien filtrée par categorie
            presenter.filtrerParCategorie(Category.WORK)

            assertEquals(2, view.tachesAffichees?.size)
            view.tachesAffichees?.forEach {
                assertEquals(Category.WORK, it.category)
            }
        }

        @Test
        fun `filtrerParStatut doit retourner uniquement les taches completees`() {
            //verifie que la liste des taches est bien filtrée par statut
            presenter.filtrerParStatut(true)

            assertEquals(2, view.tachesAffichees?.size)
            view.tachesAffichees?.forEach {
                assertTrue(it.isDone)
            }
        }


        class FakeListView : TaskListContract.View {
            var tachesAffichees: List<Task>? = null

            override fun afficherTaches(tasks: List<Task>) {
                tachesAffichees = tasks
            }
        }

    // Classes factices pour simuler le repository et la vue
        class FakeTaskRepository : TaskRepositoryInterface {
            private val tasks = mutableListOf<Task>()

            override fun getAll(): List<Task> = tasks.toList()
            override fun add(task: Task) { tasks.add(task) }
            override fun update(task: Task) {
                val index = tasks.indexOfFirst { it.id == task.id }
                if (index != -1) tasks[index] = task
            }
            override fun delete(task: Task) { tasks.removeIf { it.id == task.id } }
            override fun clear() { tasks.clear() }
        }

}