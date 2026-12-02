# Java Quest : Grand Line Road Trip

Jeu de rôle (RPG) narratif en console développé en Java dans le cadre du module **Langage Java & Tests Unitaires**. Inspiré de l'univers *shonen* de la piraterie, le joueur incarne un capitaine qui choisit son style de combat et traverse trois îles emblématiques de Grand Line pour vaincre de redoutables adversaires.

## Développeur
- **Anjara Jordy Rahantanirina**

## Environnement technique
- **Langage :** Java (JDK 21)
- **IDE :** IntelliJ IDEA Community Edition
- **Framework de tests :** JUnit 5 (`org.junit.jupiter.api`)
- **Gestion de versions :** Git / GitHub

## Architecture du projet
Le code est séparé en deux classes pour isoler les règles du jeu de l'affichage console et faciliter les tests unitaires :
- `src/PirateRpg.java` : Contient uniquement la logique métier et les calculs purs sous forme de méthodes `static` (styles, statistiques, multiplicateurs d'affinité, dégâts, gestion des PV, soins et comptage d'inventaire), sans `Scanner` ni `System.out.println`.
- `src/Main.java` : Gère le journal de bord, la narration, la saisie sécurisée au clavier (`Scanner`), les tableaux d'étapes/inventaire et les combats au tour par tour.
- `test/PirateRpgTest.java` : Contient la suite de 12 tests unitaires JUnit 5.

## Lancer le jeu et les tests

### 1. Lancer le jeu (Console)
1. Ouvrir le projet dans **IntelliJ IDEA**.
2. Ouvrir le fichier `src/Main.java`.
3. Cliquer sur la flèche verte **Run** à côté de la méthode `main(String[] args)` (ou `Maj + F10`).
4. Suivre les instructions dans le terminal intégré pour créer son capitaine et naviguer sur Grand Line.

### 2. Lancer les tests unitaires (JUnit 5)
1. Ouvrir le fichier `test/PirateRpgTest.java`.
2. Cliquer sur la flèche verte **Run** à côté de la classe `PirateRpgTest`.
3. Vérifier dans l'onglet **Run** que les **12 tests** passent au vert.

## Fonctionnalités réalisées
- **Création du capitaine :** Saisie du nom contrôlée et choix parmi **6 styles de combat** aux statistiques propres (`Haki`, `Épéiste`, `Sniper`, `Paramecia`, `Zoan`, `Logia`).
- **Système d'affinités :** Boucle circulaire d'avantages (`x1.5`) et de faiblesses (`x0.75`) entre les 6 styles.
- **Aventure en 3 étapes :** Traversée de l'**Île d'Alabasta** (*Sir Crocodile*), de la **Forteresse d'Enies Lobby** (*Rob Lucci*) et de la **Prison d'Impel Down** (*Magellan*), avec une fin de victoire et une fin de défaite.
- **Combats au tour par tour :** Attaque du joueur, calcul des dégâts avec arrondi, riposte de l'ennemi uniquement s'il est encore vivant, et blocage des PV à `0`.
- **Inventaire et soins :** Gestion d'un stock de **5 Escargophones médicaux** (`+35 PV`, plafonné aux PV maximums) via des tableaux et une boucle `for`, utilisables en combat ou depuis le journal de bord, avec gain d'un objet après chaque victoire.
- **Robustesse :** Contrôle des saisies invalides au clavier sans plantage et levée d'exceptions (`IllegalArgumentException`) sur les paramètres incohérents.

## Tests unitaires et exemple de débogage
- **Couverture JUnit 5 :** 12 tests organisés selon le modèle **AAA** (*Arrange, Act, Assert*) couvrant les cas nominaux, limites (`0 PV`, `1 PV`, plafond `pvMax`, stock vidé à `0`, tableau vide) et invalides (`assertNull`, `assertThrows`) sur trois mécanismes (Création/État, Combat, Inventaire/Soin).
- **Bug identifié et corrigé :** Lors de l'écriture du test `determinerStyleLimitesEtInvalides()`, le cas invalide testait initialement `assertNull(PirateRpg.determinerStyle(1))`, provoquant un échec JUnit (`Expected: null, Actual: Haki`). L'analyse de la trace d'erreur et l'exécution pas-à-pas au débogueur (`F10`) ont confirmé que `1` était la borne inférieure valide (`STYLE_HAKI`), permettant de corriger le test avec les valeurs hors bornes `0` et `7`.
