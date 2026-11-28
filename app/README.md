# Tempo – Gestionnaire de Tâches Android (MVP)

## Description

Tempo est une application Android native développée en Kotlin permettant une gestion efficace des tâches quotidiennes. L'application met l'accent sur l'organisation par catégories et niveaux de priorité, tout en offrant une interface fluide et moderne.

Le projet respecte rigoureusement l'architecture **MVP (Modèle-Vue-Présentateur)** et utilise un stockage local sur le téléphone.

---

## Fonctionnalités

- Créer, modifier et supprimer des tâches
- Marquer une tâche comme complétée ou à faire
- Filtrer les tâches par catégorie (Travail, Personnel, École, Autre)
- Filtrer les tâches par statut (complétée / à faire)
- Affichage visuel de la priorité (couleur : Haute = rouge, Moyenne = orange, Basse = vert)
- Interface simple avec RecyclerView et boutons de filtre
  -Validation des données : titre, description, catégorie et priorité obligatoires
- Support des tests unitaires et E2E avec Espresso

---

## Organisation & UI

- **Filtrage :** Trier par catégorie (Travail, Personnel, École, Autre) ou par statut (Complétée / À faire)
- **Interface :** Utilisation d'un RecyclerView, de boutons de filtre (Chips) et d'un Floating Action Button (FAB)
- **Gestuelle :** Suppression d'une tâche par Swipe (glissement) ou par appui long

---

## Structure du projet

L'application est organisée selon une séparation claire des responsabilités :

app/src/main/java/com/example/myapplication/
├─ adapter/ # Gestion de l'affichage de la liste (RecyclerView)
├─ app/ # Instance globale (TodoApplication)
├─ contract/ # Interfaces définissant les contrats View & Presenter
├─ model/ # Logique de données : Task, Category, Priority, Repository
├─ presenter/ # Logique d'affaires (intermédiaire entre Vue et Modèle)
├─ view/ # UI : SplashActivity, MainActivity, AddEditTaskActivity

### Layouts principaux

- `activity_main.xml` : Liste principale et barre de filtres
- `activity_add_edit_task.xml` : Formulaire d'ajout et d'édition
- `item_task.xml` : Design individuel d'une tâche dans la liste

---

## Tests

### Tests unitaires (Logique)

- Validation de la création d’une tâche avec données valides
- Validation obligatoire du titre (ne peut pas être vide)
- Changement du statut de complétion (`isDone`)
- Suppression d’une tâche du dépôt
- Vérification des algorithmes de filtrage par catégorie

### Tests E2E (Interface avec Espresso)

- Parcours complet : Création d’une tâche → Affichage → Marquage complété → Suppression
- Parcours de filtrage : Création de plusieurs tâches et vérification des résultats après application des filtres

---

## Installation et Exécution[myapplication](src/main/java/com/example/myapplication)

### Prérequis

- Android Studio
- SDK Android 36.1 pour compiler
- Kotlin 1.8+

### Étapes

1.Cloner le projet :
`bash git clone https://git.dti.crosemont.quebec/2482209/projetnative2d.git `
2.Ouvrir Android Studio et sélectionner le dossier du projet
3.Laisser Gradle télécharger les dépendances nécessaires
4.Sélectionner un appareil (ex: Pixel 4) et cliquer sur Run (Shift + F10)

### Utilisattion de l'intelligence artificielle (IA)

Pour ce projet, j'ai utilisé des outils d'IA générative ainsi que des ressources pédagogiques en ligne pour mieux comprendre certains concepts et corriger des erreurs.
###Outils et ressources utilisées

- **ChatGPT (OpenAI)** : pour comprendre certains concepts de Kotlin, l’architecture MVP, et analyser des erreurs rencontrées dans le code.
- **YouTube et sites éducatifs** : pour consulter des tutoriels sur Kotlin, RecyclerView, et la gestion des événements Android.

### Utilisations de l'IA

- Aide à comprendre la logique de certaines fonctions et classes.
- Explications sur la gestion des erreurs et la correction de bugs.
