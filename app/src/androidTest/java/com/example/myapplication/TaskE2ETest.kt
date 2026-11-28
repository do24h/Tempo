package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.longClick
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.RootMatchers.isPlatformPopup
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myapplication.model.TaskRepository
import org.hamcrest.CoreMatchers.allOf
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TaskE2ETest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testCreerTacheEtVerifierPresence() {
        //verification que  l'utilisateur  peut cree une tache et apparait dans la liste
        val title = "Tâche Tempo ${System.nanoTime()}"
        createTask(title)
        onView(withText(title)).check(matches(isDisplayed()))
        activityRule.scenario.onActivity { activity ->
            val saved = TaskRepository(activity.getSharedPreferences("tempo_tasks", 0))
            val task = saved.getAll().single { it.title == title }
            assertTrue(task.description.isNotBlank())
            (activity.application as com.example.myapplication.app.TodoApplication)
                .repository.delete(task)
        }
    }

    @Test
    fun testEchecSauvegardeSiTitreVide() {
        //verification que  l'utilisateur  ne peut pas creer une tache sans titre
        onView(withId(R.id.fab)).perform(click())
        onView(withId(R.id.btnSave)).perform(scrollTo(), click())
        onView(withText("Le titre ne peut pas être vide"))
            .check(matches(isDisplayed()))
    }
    @Test
    fun testParcoursComplet() {
        val title = "Parcours Tempo ${System.nanoTime()}"
        val edited = "$title modifié"
        createTask(title)
        onView(withText(title)).perform(click())
        onView(withId(R.id.titre)).perform(replaceText(edited), closeSoftKeyboard())
        onView(withId(R.id.btnSave)).perform(scrollTo(), click())
        onView(withText(edited)).check(matches(isDisplayed()))
        onView(withText(edited)).perform(longClick())
        onView(withText("Oui")).perform(click())
        onView(withText(edited)).check(doesNotExist())
    }

    private fun createTask(title: String) {
        onView(withId(R.id.fab)).perform(click())
        onView(withId(R.id.titre)).perform(replaceText(title))
        onView(withId(R.id.description)).perform(typeText("Test Tempo"), closeSoftKeyboard())
        selectDropdownOption(R.id.tilCategory, R.string.filter_personal)
        selectDropdownOption(R.id.tilPriority, R.string.priority_high_label)
        onView(withId(R.id.btnSave)).perform(scrollTo(), click())
    }

    private fun selectDropdownOption(containerId: Int, labelId: Int) {
        onView(allOf(
            withId(com.google.android.material.R.id.text_input_end_icon),
            isDescendantOfA(withId(containerId))
        )).perform(scrollTo(), click())
        onView(withText(labelId)).inRoot(isPlatformPopup()).perform(click())
    }
}
