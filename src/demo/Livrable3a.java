package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardRandom;
import tower.*;
import util.Position;
import java.util.Random;

/**
 * Livrable 3a — démo du mode 1 (BoardRandom) avec tours et tirs.
 * Usage : java demo.Livrable3a <largeur> <hauteur> <nbBallons>
 */
public class Livrable3a {

    public static void main(String[] args) {
        int width = 10, height = 10, nbBalloons = 5;
        if (args.length >= 3) {
            width      = Integer.parseInt(args[0]);
            height     = Integer.parseInt(args[1]);
            nbBalloons = Integer.parseInt(args[2]);
        } else {
            System.out.println("Usage: java demo.Livrable3a <largeur> <hauteur> <nbBallons>");
            System.out.println("Valeurs par défaut : 10 10 5");
        }

        BoardRandom board = new BoardRandom(width, height);
        board.placeRandomTowers(2);

        System.out.println("--- Plateau initial ---");
        board.displayBoard();
        System.out.println("----------------------");


        // placements des differenycs types de tours
        System.out.println("\n--- Placement des tours (2 de chaque type) ---");

        // Liste des noms de classes ou types pour l'affichage
        String[] towerTypes = {"Monkey", "Gorilla", "Bomb", "Ice", "Slow", "Needle", "Sniper"};
        Random rand = new Random();

        for (String type : towerTypes) {
            int placedCount = 0;

            while (placedCount < 2) {

                int x = rand.nextInt(width);
                int y = rand.nextInt(height);
                Position pos = new Position(x, y);

                if (board.getCell(pos).isBuildable() && !board.hasTower(x, y)) {

                    Tower t = null;
                    switch (type) {
                        case "Monkey": t = new MonkeyTower(pos); break;
                        case "Gorilla": t = new Gorilla(pos); break;
                        case "Bomb": t = new BombTower(pos); break;
                        case "Ice": t = new IceTower(pos); break;
                        case "Slow": t = new SlowTower(pos); break;
                        case "Needle": t = new NeedleTurret(pos); break;
                        case "Sniper": t = new SniperMonkey(pos); break;
                    }

                    if (t != null) {
                        board.addTower(t);
                        board.getCell(pos).addTower(t);
                        placedCount++;
                    }
                }
            }
            if (placedCount < 2) {
                System.out.println("Attention : Pas assez de place pour toutes les tours de type " + type);
            }
        }

        //Création et ajout des ballons
        System.out.println("--- Création de " + nbBalloons + " ballons ---");
        if (board.getPath().isEmpty()) {
            System.out.println("Erreur critique : Pas de chemin généré !");
            return;
        }

        Position startPos = board.getPath().get(0);

        for (int i = 0; i < nbBalloons; i++) {
            // Vitesse aléatoire entre 0.5 et 1.2 par exemple
            double speed = 0.5 + rand.nextDouble() * 0.7;
            int balloonType = rand.nextInt(3); // 0, 1 ou 2

            Balloon b;
            switch (balloonType) {
                case 0: b = new L1RedBalloon(startPos, speed); break;
                case 1: b = new L2BlueBalloon(startPos, speed); break;
                default: b = new L4GreenBalloon(startPos, speed); break;
            }

            boolean added = board.addBalloon(b);
            if (added) {
                System.out.println(" -> Ballon " + (i+1) + " (Type: " + b.getClass().getSimpleName() + ", PV: " + b.getHp() + ")");
            }
        }

        // 5. Boucle de simulation
        System.out.println("\n--- DÉBUT DE LA SIMULATION ---");
        board.displayBoard();

        int tickCount = 0;
        int maxTicks = 10000; // Sécurité anti-boucle infinie

        while (board.hasBalloonsRemaining() && tickCount < maxTicks) {
            tickCount++;
            board.tick();
            board.displayBoard();
        }

        System.out.println("--- FIN DE LA SIMULATION (Total ticks: " + tickCount + ") ---");
        if (tickCount >= maxTicks) {
            System.out.println("Arrêt forcé : simulation trop longue.");
        }
    }
    }

