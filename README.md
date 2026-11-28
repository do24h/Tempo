# Tempo — Gestionnaire de tâches Android

Tempo est une application Android native qui permet d’organiser ses tâches quotidiennes. Elle a été développée à partir du projet scolaire `projetnative2d`, puis retravaillée avec une nouvelle interface et une sauvegarde des tâches sur l’appareil.

## Fonctionnalités

- Créer, modifier et supprimer des tâches.
- Assigner à chaque tâche une catégorie et un niveau de priorité.
- Marquer les tâches comme terminées et filtrer la liste par catégorie ou par statut.
- Retrouver ses tâches après avoir fermé et rouvert l’application.

## Technologies

Kotlin, vues Android en XML, Material Components, architecture MVP et stockage local avec SharedPreferences. Les tests utilisent JUnit et Espresso.

## Lancer le projet

1. Ouvrir la racine du dépôt dans Android Studio.
2. Synchroniser Gradle avec le JDK 21 et le SDK de compilation Android 36.1.
3. Sélectionner un émulateur ou un appareil Android compatible (Android 7.0 ou plus récent), puis cliquer sur **Run**.

## Vérification

La version Tempo a été compilée et lancée sur un Pixel 7 émulé. Les 10 tests unitaires et les 3 tests d’interface de Tempo ont passé. Ils couvrent notamment la création, la modification, la suppression, la validation et la sauvegarde locale.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```
