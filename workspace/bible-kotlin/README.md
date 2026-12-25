# Projet Android / Kotlin : Sainte Bible (APK)

Ce dossier contient le code source complet d'une application Android native développée en **Kotlin** pour la lecture de la Sainte Bible.

## Structure du projet Kotlin :
- `app/src/main/java/com/bible/app/MainActivity.kt` : Code source principal en Kotlin gérant la logique de navigation (livres, chapitres, versets, thèmes).
- `app/src/main/res/layout/activity_main.xml` : Interface utilisateur Android (Spinners, ScrollView, Boutons).
- `app/src/main/AndroidManifest.xml` : Configuration de l'application Android.
- `app/build.gradle` : Configuration Gradle et dépendances AndroidX.

## Comment générer l'APK :
1. Ouvrir le dossier `workspace/bible-kotlin` dans **Android Studio**.
2. Lancer la compilation (Build > Build Bundle(s) / APK(s) > Build APK(s)).
3. Récupérer l'APK généré pour l'installer sur téléphone Android.
