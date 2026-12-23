# Tower Defense en Java

Un jeu de tower defense jouable en interface graphique ou dans le terminal : on place des tours, on les améliore et on arrête 10 vagues de ballons.

![Plateau de jeu](captures/plateau.png)

## Lancer

Il faut Java et Make.

```bash
make jar
java -jar jar/towerdefense-gui.jar
```

En mode terminal, avec la largeur et la hauteur du plateau :

```bash
java -jar jar/towerdefense-a-interactive.jar 15 10
```

Lancer les 140 tests JUnit :

```bash
make runtests
```

## Ce que contient le jeu

- 7 types de tours, avec des tirs directs, des tirs de zone et des effets de gel ou de ralentissement
- 3 types de ballons et 2 types de plateaux
- Des améliorations de tours que l'on peut appliquer puis annuler
- Un mode joueur et un mode où un bot choisit ses actions au hasard

## Architecture

| Paquetage | Rôle |
| --- | --- |
| `board` | Plateaux, cases et chemins |
| `balloon`, `tower`, `projectile` | Hiérarchies de classes des éléments du jeu |
| `evolution` | Améliorations réversibles des tours |
| `game.action` | Actions du joueur, avec le pattern **Command** |
| `gui` | Interface graphique Swing |

Les choix de conception et les diagrammes UML sont détaillés dans [RAPPORT.md](RAPPORT.md).

## Équipe

Projet de L2 Informatique à l'Université de Lille (2026), réalisé à quatre : Yastene Chemam, Igor Belyaev, Oscar Abidi et David Kahak.

**Contributions principales de David Kahak :** la classe `Balloon` (déplacement, gel, ralentissement), `GameManager`, le système d'actions (placer, améliorer, annuler), ainsi que des tests JUnit sur les évolutions et les plateaux.
