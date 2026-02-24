package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import board.BoardRandom;
import util.Position;

import java.util.Random;

public class Livrable2a {

    public static void main(String[] args) {

        if (args.length < 3) {
            System.out.println("Usage: java Livrable2a <largeur> <hauteur> <nbBallons>");
            System.out.println("Utilisation des valeurs par défaut : 10 10 3");
            args = new String[]{"10", "10", "3"};
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);
        int nbBalloons = Integer.parseInt(args[2]);

        BoardRandom board1 = new BoardRandom(width, height);
        System.out.println("--- Plateau généré ---");
        board1.displayBoard();
        System.out.println("----------------------");

        Position startPos = board1.getPath().get(0);
        Random random = new Random();

        System.out.println("Création de " + nbBalloons + " ballons avec vitesses aléatoires...");
        for (int i = 0; i < nbBalloons; i++) {
            double randomSpeed = 0.5 + random.nextDouble();

            Balloon b = new L1RedBalloon(startPos, randomSpeed);

            boolean isAdded = board1.addBalloon(b);
            
            if (isAdded) {
                System.out.println(" -> Ballon " + (i + 1) + " créé (Vitesse: " + String.format("%.2f", randomSpeed) + ")");
            } else {
                System.out.println(" -> Impossible de créer le Ballon " + (i + 1) + " : Case de départ pleine.");
            }
        }

        System.out.println("\n--- Début de la simulation ---");

        int time = 0;

        while (board1.hasBalloonsRemaining()) {
            time++;
            int escapedCount = board1.tick();

            System.out.println("\n--- Temps t = " + time + " ---");
            board1.displayBoard();

            if (escapedCount > 0) {
                for (int i = 0; i < escapedCount; i++) {
                    System.out.println("Un ballon est sorti du plateau au temps t = " + time);
                }
            }
        }

        System.out.println("--- Tous les ballons ont fini leur parcours. Fin de la simulation. ---");
    }

}
