package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardRandom;
import java.util.Random;
import util.Position;

/**
 * Livrable 4a — Mode 1 (BoardRandom) avec tours, évolutions et 10 manches.
 * Usage : java demo.Livrable4a &lt;largeur&gt; &lt;hauteur&gt; &lt;nbBallons&gt;
 */
public class Livrable4a {

    public static void main(String[] args) {
        int width = 15, height = 10, nbBalloons = 5;
        if (args.length >= 3) {
            width      = Integer.parseInt(args[0]);
            height     = Integer.parseInt(args[1]);
            nbBalloons = Integer.parseInt(args[2]);
        } else {
            System.out.println("Usage: java demo.Livrable4a <largeur> <hauteur> <nbBallons>");
            System.out.println("Valeurs par défaut : 15 10 5");
        }

        BoardRandom board = new BoardRandom(width, height);
        board.placeRandomTowers(2);

        System.out.println("--- Plateau initial ---");
        board.displayBoard();
        System.out.println("----------------------");

        if (board.getPath().isEmpty()) {
            System.out.println("Erreur : aucun chemin généré.");
            return;
        }

        Random rand = new Random();
        Position startPos = board.getPath().get(0);

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println("\n========== MANCHE " + manche + "/10 ==========");

            if (manche <= 5) {
                LivrableMain.applyEvolutions(board);
            } else {
                LivrableMain.revertEvolutions(board);
            }
            LivrableMain.displayEvolutions(board);

            // Créer les ballons pour cette manche
            for (int i = 0; i < nbBalloons; i++) {
                double speed = 0.3 + rand.nextDouble() * 0.7;
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0:  b = new L1RedBalloon(startPos, speed); break;
                    case 1:  b = new L2BlueBalloon(startPos, speed); break;
                    default: b = new L4GreenBalloon(startPos, speed);
                }
                board.addBalloon(b);
            }

            // Boucle de jeu de la manche
            int ticks = 0;
            int maxTicks = 10000;
            while (board.hasBalloonsRemaining() && ticks < maxTicks) {
                board.tick();
                ticks++;
            }
            if (ticks >= maxTicks) {
                System.out.println("[Arrêt forcé : manche trop longue]");
            }

            System.out.println("--- Fin de la manche " + manche + " ---");
            board.clearBalloons();
            board.clearProjectiles();
            board.resetTickCount();
        }

        System.out.println("\n=== Fin de la partie ===");
    }

}
