package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardLinear;
import evolution.Evolution;
import tower.Tower;
import util.Direction;
import util.Position;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Livrable 4b — Mode 2 (BoardLinear) avec tours, évolutions et 10 manches.
 * Usage : java demo.Livrable4b &lt;largeur&gt; &lt;hauteur&gt; &lt;nbChemins&gt;
 */
public class Livrable4b {

    public static void main(String[] args) {
        int width = 12, height = 8, nbPaths = 4;
        if (args.length >= 3) {
            width   = Integer.parseInt(args[0]);
            height  = Integer.parseInt(args[1]);
            nbPaths = Integer.parseInt(args[2]);
        } else {
            System.out.println("Usage: java demo.Livrable4b <largeur> <hauteur> <nbChemins>");
            System.out.println("Valeurs par défaut : 12 8 4");
        }
        if (nbPaths > (width + height)) {
            System.out.println("Nombre de chemins trop élevé, utilisation de la valeur par défaut : 4");
            nbPaths = 4;
        }

        BoardLinear board = new BoardLinear(width, height, nbPaths);
        board.placeRandomTowers(2);

        System.out.println("--- Plateau initial ---");
        board.displayBoard();
        System.out.println("----------------------");

        List<Position>  starts     = board.getPathStarts();
        List<Direction> directions = board.getPathDirections();
        Random rand = new Random();

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println("\n========== MANCHE " + manche + "/10 ==========");

            if (manche <= 5) {
                applyEvolutions(board);
            } else {
                revertEvolutions(board);
            }
            displayEvolutions(board);

            // Créer un ballon par chemin pour cette manche
            for (int i = 0; i < starts.size(); i++) {
                double speed = 0.3 + rand.nextDouble() * 0.7;
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0:  b = new L1RedBalloon(starts.get(i),  speed, directions.get(i)); break;
                    case 1:  b = new L2BlueBalloon(starts.get(i), speed, directions.get(i)); break;
                    default: b = new L4GreenBalloon(starts.get(i), speed, directions.get(i));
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

    private static void applyEvolutions(BoardLinear board) {
        for (Tower t : board.getTowers()) {
            boolean ok = t.applyNextEvolution();
            if (ok) {
                System.out.println("  [" + t.getClass().getSimpleName()
                    + "] Evolution appliquée : " + t.getLastAppliedEvolution().getName());
            }
        }
    }

    private static void revertEvolutions(BoardLinear board) {
        for (Tower t : board.getTowers()) {
            Evolution last = t.getLastAppliedEvolution();
            boolean ok = t.removeLastEvolution();
            if (ok && last != null) {
                System.out.println("  [" + t.getClass().getSimpleName()
                    + "] Evolution retirée : " + last.getName());
            }
        }
    }

    private static void displayEvolutions(BoardLinear board) {
        for (Tower t : board.getTowers()) {
            List<Evolution> applied = t.getAppliedEvolutions();
            String evos = applied.isEmpty() ? "aucune"
                : applied.stream().map(Evolution::getName).collect(Collectors.joining(", "));
            System.out.println("  [" + t.getClass().getSimpleName() + "] Evolutions actives : " + evos);
        }
    }
}
