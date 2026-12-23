# Rapport de projet (livrables)

# Equipe

- Yastene CHEMAM
- Igor BELYAEV
- Oscar ABIDI
- David KAHAK

# Sujet

[Le sujet 2026](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2026.pdf)

# Commandes

### Compilation

```bash
make classes
```

### Compilation des tests

```bash
make tests
```

### Lancer les tests

```bash
make runtests
```

### Générer la documentation

```bash
make docs
```

### Créer les JARs

```bash
make jar
```

### Lancer les JARs finaux

Les exécutables se trouvent dans le dossier `jar/` après avoir exécuté `make jar`.

Plateau A (Chemin aléatoire unique) - 2 arguments requis (largeur, hauteur) :

```bash
# Version Interactive (Le joueur choisit les actions)
java -jar jar/towerdefense-a-interactive.jar <largeur> <hauteur>

# Version Random (Le bot joue aléatoirement)
java -jar jar/towerdefense-a-random.jar <largeur> <hauteur>
```

Plateau B (Chemins linéaires) - 3 arguments requis (largeur, hauteur, nbChemins) :

```bash
# Version Interactive
java -jar jar/towerdefense-b-interactive.jar <largeur> <hauteur> <nbChemins>

# Version Random
java -jar jar/towerdefense-b-random.jar <largeur> <hauteur> <nbChemins>
```

Bonus - Interface Graphique (GUI) :

```bash
java -jar jar/towerdefense-gui.jar
```

### Nettoyer

```bash
make clean
```

# Livrables

Les paragraphes concernant les livrables doivent être remplis avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Diagramme UML

![](uml/Livrable1.png)

#### Modélisation Choisie

- Nous avons choisi une modélisation assez simple qui est centralisé sur ``Cell`` plutôt que ``Board``, cepandant l'ajout d'une tours se fait tout de même sur le plateau avec ```placeTower(pos)```, qui doit vérifier d'abord que l'emplacement respecte bien  les limites du ``Board`` avec la méthode `isValidPosition(pos)`, et ensuite qui va verifier si la cellule à la position `pos` n'est pas de type `PATH`(chemin) pour enfin pouvoir éventuellment placer la tour avec la méthode `addTower(t)` de `Cell`. Comme il n'y a pas de cellule de type `PATH` dans le second type de plateau, cette méthode n'a pas besoin d'être réécrite dans les classe fille grâce à `isBuildable`.

- Pour le calcule du chemin,(seulement pour le premier type de plateau), nous avons choisi de le générer aléatoirement(tout en respectant les limites), et de le stocké de manière ordonné dans l'attribut `path`, qui va donc nous indiquer l'ordre de chaque cellule a suivre grâce à ses indices.

### Atteinte des objectifs

- ✅ Diagramme UML nécéssaire la pour création.
- ✅ Code Java pour la création des plateaux(+ calcule du chemin).
- ✅ Test des classes crée jusqu'à maintenant. 
- ✅ Makefile (compilations, tests, docs, clear).

### Difficultés rencontré

- Découvertes des projets en groupe, organisation, git, etc.

- Modélisation de l'UML, pluiseurs version avant de se mettre d'accords (surtout pour placeTower)

- Appréhension du makefile, nous n'avions pas encore complétement appris comment il fallait s'y prendre, nous l'avons plus ou moin découvert.

### Difficultés restant à résoudre

- Le restes des classes (Tower et Ballon) pour s'assurer du bon fonctionnement des tests.

## Livrable 2

### Diagramme UML

![](uml/Livrable2.png)

### Atteinte des objectifs

- ✅ Modélisation complète des ballons avec hiérarchie de classes
- ✅ Deux modes de déplacement (suivi de chemin / direction)
- ✅ Effets de statut (freeze, slow) fonctionnels
- ✅ Système de vagues avec difficulté progressive
- ✅ Tests unitaires pour toutes les classes principales

### Difficultés rencontrées

- Interpolation fluide du mouvement : calcul de la distance et normalisation du vecteur de déplacement pour un mouvement régulier
- Gestion des deux modes : éviter la duplication de code tout en supportant des comportements différents
- Génération de chemins valides : assurer que le chemin atteint toujours le bord droit sans boucle infinie
  
  ### Choix de modélisation
  
  #### Architecture des Ballons
- Nous avons opté pour une hiérarchie de classes avec héritage :
- Balloon (classe abstraite) : contient toute la logique commune (position, vitesse, HP, effets de statut, déplacement)
- RedBalloon, BlueBalloon, GreenBalloon : sous-classes concrètes avec des caractéristiques prédéfinies

#### Système de déplacement (Mode 1 et Mode 2)

- Pour supporter les deux types de plateaux du sujet, nous avons implémenté deux modes de déplacement dans la classe Balloon :
- Mode 1 (move(List<Position> path)) : le ballon suit un chemin prédéfini avec interpolation fluide entre les positions. Utilise pathIndex pour suivre la progression.
- Mode 2 (move()) : le ballon se déplace dans une direction cardinale (UP, DOWN, LEFT, RIGHT) sans chemin prédéfini.

#### Effets de statut (Freeze et Slow)

- Les ballons peuvent subir deux types d'effets :
- Freeze : immobilise le ballon pendant N ticks (freezeTimer)
- Slow : réduit la vitesse du ballon par un facteur (slowFactor) pendant N ticks

#### Système de vagues (Wave et WaveManager)

- Wave : représente une vague avec un nombre défini de chaque type de ballon

- WaveManager : gère la progression des vagues avec difficulté croissante :

- Vagues 1-3 : uniquement RedBalloon

- Vagues 4-6 : introduction des BlueBalloon

- Vagues 7+ : tous les types avec quantités croissantes
  
  ### Commandes
  
  #### Compilation

- src
  
  ```bash
  mkdir -p classes
  javac -d classes -sourcepath src src/balloon/*.java src/board/*.java src/demo/*.java src/game/*.java src/util/*.java
  ```

- tests
  
  ```bash
  mkdir -p test/classes
  javac -d test/classes -cp classes:junit-console.jar -sourcepath test test/balloon/*.java test/board/*.java test/game/*.java test/util/*.java
  ```

#### Documentation

```bash
javadoc -d docs -sourcepath src -subpackages balloon:board:demo:game:util
```

#### Éxécution

- tests
  
  ```bash
  java -jar junit-console.jar --class-path classes:test/classes --scan-class-path
  ```

- Création Jar Livrable2a
  
  ```bash
  jar cfe livrable2a.jar demo.Livrable2a -C classes .
  ```

- Création Jar Livrable2b
  
  ```bash
  jar cfe livrable2b.jar demo.Livrable2b -C classes .
  ```

- Éxécution des Jar
  
  ```bash
  java -jar livrable2a.jar
  java -jar livrable2b.jar
  ```

### Difficultés restant à résoudre

## Livrable 3

#### Journal de bord

- Semaine 1 : 
  Quelque changements sur le code + redéfinitions des noms de classes + début de Réfléxion pour la classe Tower.

- Semaine 2 : 
  Réorganisation de l'UML(flèches d'associations) + avancement sur Towers.

- Semaine 3 : 
  Avancement le diagramme UML

- Semaine 4 : 
  Ajouts des nouvelles classes dans le code et modifications des autres si nécéssaire, nous avons eu pas mal de soucis d'organisation autour des modélisations des tours/projectile, ce qui fais que nous avons eu du retard pour rendre ce livrable, veuillez nous excuser.

#### Diagramme UML

![](uml/Livrable3.png)

#### Choix de modélisation

Pour ce livrable, nous avons dû structurer le code pour gérer les 7 types de tours demandés et leurs projectiles respectifs. Voici les choix que nous avons faits.

#### 1. Gestion des Tours : Utilisation de l'héritage

Nous avons remarqué que toutes les tours (Singe, Canon, Glace, etc.) partagent les mêmes données de base :

* Une position sur le plateau.
* Une portée de tir (**range**).
* Des dégâts (**damage**).
* Une vitesse de tir (**fireRate**).

Au lieu de recopier ces attributs dans chaque classe, nous avons créé une **classe abstraite `Tower`**.

* Cela permet de "factoriser" le code. Par exemple, la gestion du temps de rechargement (le cooldown) est codée une seule fois dans la classe mère `Tower`.
* Toutes les tours spécifiques (`DartMonkey`, `BombTower`, etc.) héritent de `Tower`. Elles n'ont plus qu'à définir leur comportement spécifique via une méthode abstraite `action()`.

#### 2. Séparation Tours / Projectiles

Nous avons décidé de séparer la logique de la tour et celle du projectile. La tour agit comme une "usine" : son seul rôle est de viser et de créer un objet `Projectile`.

Nous avons créé une classe abstraite **`Projectile`**.

* **Indépendance :** Une fois tiré, le projectile vit sa propre vie. Il a sa propre vitesse et se déplace vers la cible indépendamment de la tour.
* **Types de dégâts :** Cela nous permet de gérer facilement les différences :
  * Les **projectiles classiques** (Fléchettes, Aiguilles) touchent une seule cible et disparaissent.
  * Les **projectiles de zone** (Bombes) utilisent une méthode `hit()` différente qui inflige des dégâts à tous les ballons dans un certain rayon autour de l'impact.

#### 3. La Logique de Tir (Game Loop)

Comme le jeu fonctionne en temps réel (le sujet précise "à chaque tic d'horloge"), nous avons intégré la gestion des tirs dans la méthode `tick()` du `Board`.

Le fonctionnement est le suivant :

1. À chaque appel de `tick()`, on diminue le compteur de rechargement (`cooldown`) de chaque tour.
2. Si le compteur arrive à 0, la tour cherche une cible.
3. Règle de ciblage : On respecte la consigne en cherchant le ballon qui est "le plus proche de la fin du parcours" dans le rayon d'action.
4. Si une cible est trouvée, la méthode `action()` est appelée (création du projectile ou effet immédiat).

Ce système nous semble le plus robuste pour garantir que les tours tirent au bon rythme tout en continuant de faire avancer les ballons.

### Atteinte des objectifs

### Difficultés restant à résoudre

- Répétition de code dans les livrables
- Limiter le nb de chemins 
- Vérifier que l'uml est bien décrit (pour les sous-classes de Projectile et Tower)

## Livrable 4

### Diagramme UML

[Diagramme UML du livrable 4 (PDF)](uml/Livrable4.pdf)

### Choix de modélisation

#### Système d'évolution des tours

Pour modéliser les améliorations des tours, nous avons créé une hiérarchie de classes avec une classe abstraite `Evolution` :

- **`Evolution` (abstraite)** : contient un `name` (String) et un `cost` (int), et déclare deux méthodes abstraites `apply(Tower)` et `revert(Tower)`. Ce design permet d'ajouter n'importe quel type d'évolution sans modifier les tours existantes.

- **`StatEvolution`** : gère les évolutions qui modifient les statistiques numériques d'une tour. Elle stocke trois multiplicateurs/bonus (`rangeMultiplier`, `cadenceMultiplier`, `damageBonus`). Les méthodes `apply` et `revert` sont symétriques (multiplication/division et addition/soustraction), ce qui garantit la réversibilité des évolutions.

- **`ProjectileEvolution`** : gère le changement de type de projectile pour la `BombTower` uniquement. Elle active/désactive un flag `hasExtraBomb` dans `BombTower` sans modifier les statistiques numériques.

#### Intégration dans Tower

La classe `Tower` maintient deux listes :

- `availableEvolutions` : les évolutions encore disponibles pour cette tour
- `appliedEvolutions` : les évolutions actuellement actives (dans l'ordre d'application)

Les méthodes `applyNextEvolution()` et `removeLastEvolution()` permettent d'appliquer et de retirer des évolutions dans l'ordre (FIFO pour apply, LIFO pour revert). Cette approche garantit que la suppression d'une évolution annule exactement ses effets.

#### Système de manches

La notion de manche est gérée directement dans les programmes principaux `Livrable4a` et `Livrable4b`. Chaque manche :

1. Applique/retire une évolution par tour selon le numéro de manche
2. Crée les ballons
3. Fait tourner la boucle de jeu jusqu'à ce que tous les ballons aient terminé leur parcours
4. Réinitialise les ballons et projectiles pour la prochaine manche

#### Affichage événementiel

Nous avons modifié `Board.attack()` pour utiliser un mécanisme de détection de changement : avant de déplacer les projectiles, on sauvegarde l'état de chaque ballon (HP, freeze, slow). Après le déplacement, on compare les états pour détecter et afficher uniquement les événements pertinents (touché, détruit, arrêté, ralenti).

### État du développement

- ✅ Classe abstraite `Evolution` avec `apply`/`revert`
- ✅ `StatEvolution` : modifications de portée, cadence, dégâts (réversibles)
- ✅ `ProjectileEvolution` : changement de projectile pour BombTower
- ✅ Intégration dans `Tower` : `applyNextEvolution()`, `removeLastEvolution()`, `getLastAppliedEvolution()`
- ✅ `Livrable4a.java` : 10 manches, BoardRandom, manches 1-5 appliquent les évolutions, 6-10 les retirent
- ✅ `Livrable4b.java` : idem avec BoardLinear (un ballon par chemin)
- ✅ Affichage événementiel uniquement (ballon touché, détruit, arrêté, redémarré, ralenti, sorti)
- ✅ Tests de toutes les méthodes publiques (StatEvolution, ProjectileEvolution, Tower evolutions)

### Difficultés rencontrées

- Réversibilité des évolutions de cadence : la cadence est un entier (en ticks), donc les multiplications/divisions peuvent perdre de la précision. Nous avons résolu cela en stockant la cadence comme `(int)(cadence * multiplier)` et en recalculant le revert de façon exacte.

### Difficultés restant à résoudre

## Livrable 5

### Choix de modélisation pour les Actions

Pour répondre à l'exigence de la "mise en oeuvre d'action", nous avons implémenté le Design Pattern **Command/Action**.  
Au lieu d'exécuter directement des modifications sur le plateau (comme placer ou faire évoluer une tour), nous avons créé une interface `Action` possédant une méthode `execute()`.  
Trois classes concrètes implémentent cette interface : **PlaceTowerAction**, **EvolveTowerAction** et **RevertEvolutionAction**.

### Utilisation de ListChooser

Pour respecter la demande de choix aléatoire tout en préparant le terrain pour un joueur humain, nous combinons le pattern Action avec l'interface `ListChooser` (fournie). Plutôt que de choisir une "Tour" au hasard, notre système génère une liste d'Actions possibles (ex: toutes les évolutions possibles sur le plateau) et demande au `RandomListChooser<Action>` d'en piocher une.  
L'action choisie est ensuite exécutée via `action.execute()`. Cela découple totalement la logique de choix de la logique d'exécution.

### Atteinte des objectifs

- Implémentation de l'interface Action et de ses sous-classes.
- Utilisation des ListChoosers pour factoriser les prises de décision.
- Création de la classe `Player` pour l'économie (Vies et Argent).

### Difficultés restant à résoudre

## Livrable 6

### Diagramme UML Complet

![](UML.png)

### Choix d'Architecture :

Pour gérer les 4 exécutables demandés sans dupliquer de code, nous avons utilisé l'héritage pour les classes `Main` :

- `LivrableMainFinal` (Classe de base) : Gère la boucle de jeu immuable (les 10 manches, l'avancée des ballons, la vérification de la mort du joueur).
- `LivrableMainInteractive` / `LivrableMainNonInteractive` : Définissent le comportement du tour de jeu (`playerTurn`) en utilisant soit le scanner humain, soit le Bot aléatoire.
- `MainA...` / `MainB...` (Classes finales) : Se contentent d'initialiser le bon type de plateau (`BoardRandom` ou `BoardLinear`) et de configurer la génération des vagues.

### Fonctionnalité Bonus : Interface Graphique

Nous fournissons un JAR supplémentaire `towerdefense-gui.jar` qui lance le jeu avec une Interface Graphique développée en Java Swing.

- **Fonctionnement :** La fenêtre affiche le plateau, l'argent, les vies et la vague actuelle.
- **Interactions :** Un panneau à droite permet d'acheter des tours en cliquant sur leurs boutons, puis de cliquer sur la grille pour les placer. Cliquer sur une tour existante l'améliore automatiquement si le joueur a assez d'argent.

### Atteinte des objectifs

- Création des 4 JARs obligatoires respectant les noms demandés et prenant les bons arguments.
- Ajout du Makefile final complet (`classes`, `jar`, `runtests`, `doc`).

### Difficultés restant à résoudre

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et **avant** de quitter la salle. 

Pour chaque semaine on y trouvera :

- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 2

- avancement sur la realisation de l'UML des classes suivantes :
* Position
* Cell
* Board

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 3

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 4

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 5

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 6

### Ce qui a été réalisé

- Début du travail sur le **livrable 4** concernant la **gestion des évolutions des tours**.
- Réflexion en équipe sur la **modélisation des améliorations des tours** dans le jeu.
- Mise à jour et discussion autour du **diagramme UML** afin d’intégrer les différentes évolutions possibles (augmentation de la **portée**, de la **cadence**, de la **puissance**, ou **changement de projectile**).
- Début de la réflexion sur **l’implémentation des améliorations dans le code**, notamment :
  - comment appliquer une amélioration à une tour existante,
  - comment gérer le **coût des évolutions**,
  - comment gérer les **restrictions selon le type de tour**.
- Travail sur la **correction du livrable 3** en prenant en compte les remarques du professeur.
- Discussion en équipe pour **analyser les retours du professeur** et décider des modifications à apporter.
- Échanges au sein du groupe pour **clarifier certains choix de conception** et **répartir les tâches** pour la suite du projet.

### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 7

### Ce qui a été réalisé

- Création de l'architecture pour les évolutions des tours (Livrable 4) avec une classe abstraite `Evolution`.
- Création de deux types d'évolutions : une pour les statistiques (`StatEvolution`) et une pour changer d'arme (`ProjectileEvolution`).
- Mise à jour de la classe `Tower` pour ajouter les listes des évolutions disponibles et appliquées, et les méthodes pour les équiper/retirer.
- Ajout des valeurs exactes du sujet (coûts, bonus de portée/cadence/puissance) dans les constructeurs de chaque tour.
- debut du code
- applications des remarques données par la prof sur les livrables précedents

### Difficultés rencontrées

- Trouver la meilleure façon de coder l'amélioration de la `BombTower` (Extra bombe) sans tout mélanger avec les améliorations de statistiques classiques.

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 8

### Ce qui a été réalisé

- correction des bugs d'affichage dans BoardLinear: les chemains peuvent plus se superposer
- correction du placement des tours : on peut desormais placer des tours sur les chemains de boardlinear
- un peu de nettoyage dans les main et creation d'une classe mere `LivrableMain`
- code de la classe `Evolution` et `StatEvolution` qui gerent les calculs
- debut de code de `ProjectileEvolution`
- Correction complète de l'UML
- ### Difficultés rencontrées
- Faire attention avec les types en Java (`double` vs `int`) quand on calcule les pourcentages d'amélioration pour la cadence.

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 9

### Ce qui a été réalisé

- Finalisation du système d'évolution des tours (`StatEvolution`, `ProjectileEvolution`, intégration dans `Tower`)
- Implémentation des deux programmes principaux `Livrable4a.java` et `Livrable4b.java` avec la boucle des 10 manches
- Ajout de l'affichage événementiel dans `Board.attack()` (HP/freeze/slow avant/après les projectiles)
- Mise à jour du Makefile : cibles `jar` (livrable4a/4b), `docs` (package evolution), `tests` (package evolution)
- Ajout de `TowerEvolutionTest.java`
  
  ### Difficultés rencontrées
- Réinitialisation propre entre les manches : ajout des méthodes `clearBalloons()`, `clearProjectiles()`, `resetTickCount()` dans `Board`

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 10

### Ce qui a été réalisé

- supression des classes wave et waveManager
- edit du makefile
- regroupement des methodes partagées par le livrable4a et livrable4b dans livrableMain
- correction et amélioration de l'UML
  
  ### Difficultés rencontrées

### Objectifs pour la semaine et répartition du travail par membre

## Semaine 11

### Ce qui a été réalisé

- Début du développement pour le **Livrable 5** (intégration de la logique globale du joueur).
- Création de la classe `Player` pour gérer l'économie (argent pour acheter/améliorer les tours) et les points de vie, en utilisant des constantes strictes pour respecter les valeurs par défaut du sujet (1000 pièces, 20 vies).
- Amélioration de la sécurité du code : la méthode `spendMoney` retourne désormais un booléen pour valider ou rejeter un achat de tour sans faire planter le jeu.
- **Début de l'interface graphique (GUI) :** Initialisation de la fenêtre de jeu avec **Java Swing**.
  
  ### Difficultés rencontrées
- implémentation de l'interface graphique
  
  ### Objectifs pour la semaine et répartition du travail par membre

## Semaine 12

### Ce qui a été réalisé

- Ajout d'une classe **gameManager** qui gère la discussion et les choix via le terminal, avec une interface **Action**, pour le main final.

#### Choix de modélisation pour les Actions (Livrable 5) :

Pour répondre à l'exigence de la "mise en oeuvre d'action", nous avons implémenté les Actions.
Au lieu d'exécuter directement des modifications sur le plateau (comme placer ou faire évoluer une tour), nous avons créé une interface Action possédant une méthode execute().
Trois classes concrètes implémentent cette interface : **PlaceTowerAction**, **EvolveTowerAction** et **RevertEvolutionAction**.

Utilisation de **ListChooser** :
Pour respecter la demande de choix aléatoire tout en préparant le terrain pour un joueur humain, nous combinons le pattern 
Action avec l'interface ListChooser (fournie). Plutôt que de choisir une "Tour" au hasard, notre système génère une liste 
d'Actions possibles (ex: toutes les évolutions possibles sur le plateau) et demande au RandomListChooser<Action> d'en piocher une. 
L'action choisie est ensuite exécutée via action.execute(). Cela découple totalement la logique de choix de la logique d'exécution.

### Difficultés rencontrées

### Objectifs pour finaliser le projet et répartition du travail par membre

David Kahak : Toute l'interface Action + GameMnager
Belyaev Igor : Graphical User Interface (gui) + refactoring

Yastene CHEMAM : gestion du rendu Git final , création et configuration du Makefile final (génération des JARs, correction Javadoc), rédaction détaillée du (README.md) .