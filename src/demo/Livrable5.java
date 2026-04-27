package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardRandom;
import game.GameManager;
import game.action.Action;
import player.Player;
import util.Position;
import util.listchooser.RandomListChooser;

import java.util.Random;

/**
 * Livrable 5 — Simulation avec le pattern Action.
 * Usage : java demo.Livrable5 &lt;largeur&gt; &lt;hauteur&gt; &lt;nbBallons&gt;
 */
public class Livrable5 {

    public static void main(String[] args) {
        // 1. Gestion des arguments en ligne de commande
        int width = 15, height = 10, nbBalloons = 5;
        if (args.length >= 3) {
            width = Integer.parseInt(args[0]);
            height = Integer.parseInt(args[1]);
            nbBalloons = Integer.parseInt(args[2]);
        } else {
            System.out.println("Usage: java demo.Livrable5 <largeur> <hauteur> <nbBallons>");
            System.out.println("Utilisation des valeurs par défaut : 15 10 5");
        }

        BoardRandom board = new BoardRandom(width, height);
        Player player = new Player();
        board.setPlayer(player);

        System.out.println("--- Plateau généré ---");
        board.displayBoard();
        System.out.println("----------------------");

        if (board.getPath().isEmpty()) {
            System.out.println("Erreur critique : Pas de chemin généré !");
            return;
        }

        RandomListChooser<Action> randomChooser = new RandomListChooser<>();
        GameManager manager = new GameManager(board, randomChooser, player);

        manager.placeInitialTowers();

        Random rand = new Random();
        Position startPos = board.getPath().get(0);

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println("\n=============================================");
            System.out.println("                 MANCHE " + manche + "/10");
            System.out.println("=============================================");

            if (manche <= 5) {
                System.out.println("\n>> Phase d'évolution (Manches 1 à 5)");
                manager.applyEvolution();
            } else {
                System.out.println("\n>> Phase de rétrogradation (Manches 6 à 10)");
                manager.revertEvolution();
            }

            System.out.println("\n");
            manager.displayEvolutions();
            System.out.println("\n>> Lancement de la vague de " + nbBalloons + " ballons...");

            for (int i = 0; i < nbBalloons; i++) {
                double speed = 0.3 + rand.nextDouble() * 0.7;
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0: b = new L1RedBalloon(startPos, speed); break;
                    case 1: b = new L2BlueBalloon(startPos, speed); break;
                    default: b = new L4GreenBalloon(startPos, speed); break;
                }
                board.addBalloon(b);
            }

            int ticks = 0;
            int maxTicks = 20000;

            while (board.hasBalloonsRemaining() && ticks < maxTicks) {
                board.tick();
                ticks++;
            }

            if (ticks >= maxTicks) {
                System.out.println("[Arrêt forcé : les ballons sont bloqués]");
            }

            System.out.println("\n--- Fin de la manche " + manche + " ---");
            if (player != null) {
                System.out.println("Joueur : " + player.getMoney() + "$ | " + player.getLives() + " Vies");
            }

            board.clearBalloons();
            board.clearProjectiles();
            board.resetTickCount();
        }

        System.out.println("\n=============================================");
        System.out.println("             FIN DE LA PARTIE");
        System.out.println("=============================================");
    }
}