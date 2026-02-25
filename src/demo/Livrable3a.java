package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardRandom;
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

        Position startPos = board.getPath().get(0);
        Random random = new Random();

        System.out.println("Création de " + nbBalloons + " ballons...");
        for (int i = 0; i < nbBalloons; i++) {
            double speed = 0.3 + random.nextDouble() * 0.7;
            int type = random.nextInt(3);
            Balloon b;
            switch (type) {
                case 0:  b = new L1RedBalloon(startPos, speed);  break;
                case 1:  b = new L2BlueBalloon(startPos, speed); break;
                default: b = new L4GreenBalloon(startPos, speed);
            }
            board.addBalloon(b);
            System.out.println(" -> Ballon " + (i + 1)
                    + " (niveau " + (type == 0 ? 1 : type == 1 ? 2 : 4) + ")"
                    + " vitesse=" + String.format("%.2f", speed));
        }

        System.out.println("\n--- Début de la simulation ---");
        while (board.hasBalloonsRemaining()) {
            board.tick();
        }
        System.out.println("--- Fin de la simulation ---");
    }
}
