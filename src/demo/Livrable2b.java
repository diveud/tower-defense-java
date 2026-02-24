package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import board.BoardRandom;
import board.BoardLinear;
import game.Wave;
import game.WaveManager;
import util.Direction;
import util.Position;

import java.util.Random;

public class Livrable2b {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Livrable2a <largeur> <hauteur> <nbChemin>");
            System.out.println("Utilisation des valeurs par défaut : 10 10 4");
            args = new String[]{"12", "6", "4"};
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);
        int nbChemin = Integer.parseInt(args[2]);

        BoardLinear board = new BoardLinear(width, height, nbChemin);
        System.out.println("--- Plateau généré ---");
        board.displayBoard();
        System.out.println("----------------------");
        Random random = new Random();

        System.out.println("Création de " + nbChemin + " ballons avec vitesses aléatoires...");
        for (int i = 0; i < nbChemin; i++) {
            double randomSpeed = 0.5 + random.nextDouble();
            
            Position startPos = board.getPathStarts().get(i);
            Direction dir = board.getPathDirections().get(i);

 
            Balloon b = new L1RedBalloon(startPos, randomSpeed, dir);

            board.addBalloon(b);
            System.out.println(" -> Ballon " + (i + 1) + " créé en (" + startPos.getX() + "," + startPos.getY() + ") - Vitesse: " + String.format("%.2f", randomSpeed) + " - Direction: " + dir);
        }

        System.out.println("\n--- Début de la simulation ---");

        int time = 0;

        while (board.hasBalloonsRemaining()) {
            time++;

            int escapedCount = board.tick();

            System.out.println("\n--- Temps t = " + time + " ---");
            board.displayBoard();

            if (escapedCount > 0) {
                for (int i = 0; i < escapedCount; i++) {
                    System.out.println(">>> Un ballon est sorti du plateau au temps t = " + time);
                }
            }
        } 

        System.out.println("--- Tous les ballons ont fini leur parcours. Fin de la simulation. ---");
    } 
}


