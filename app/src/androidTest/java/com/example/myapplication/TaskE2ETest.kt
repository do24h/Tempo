package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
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
        onView(withId(R.id.fab)).perform(click())
        onView(withId(R.id.titre)).perform(typeText("Acheter du lait"), closeSoftKeyboard())
        onView(withId(R.id.description)).perform(typeText("2% de matières grasses"), closeSoftKeyboard())
        onView(withId(R.id.btnSave)).perform(click())
        onView(withText("Acheter du lait")).check(matches(isDisplayed()))
    }

    @Test
    fun testEchecSauvegardeSiTitreVide() {
        //verification que  l'utilisateur  ne peut pas creer une tache sans titre
        onView(withId(R.id.fab)).perform(click())
        onView(withId(R.id.btnSave)).perform(click())
        onView(withText("Le titre ne peut pas être vide"))
            .check(matches(isDisplayed()))
    }
    @Test
    fun testParcoursComplet() {
        //verfication que l'utilisateur peut creer une tache, la cocher, la supprimer
        onView(withId(R.id.fab)).perform(click())

        onView(withId(R.id.titre)).perform(typeText("Test"), closeSoftKeyboard())
        onView(withId(R.id.btnSave)).perform(click())

        onView(withText("Test")).check(matches(isDisplayed()))

        // cocher tâche
        onView(withId(R.id.taskCheck)).perform(click())

        // supprimer
        onView(withId(R.id.btnDelete)).perform(click())
    }
}