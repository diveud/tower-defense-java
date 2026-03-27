package demo;

import board.Board;
import evolution.Evolution;
import java.util.List;
import java.util.stream.Collectors;
import tower.Tower;

public class LivrableMain {

    
    private static final int TICK_MS = 100;

    public static void lancerSimulation(Board board) {
        System.out.println("\n--- DÉBUT DE LA SIMULATION ---");
        board.displayBoard();

        int tickCount = 0;
        int maxTicks = 10000; 

        while (board.hasBalloonsRemaining() && tickCount < maxTicks) {
            tickCount++;
            board.tick();
            System.out.println("\n");
            System.out.println("========== " + (tickCount * TICK_MS) + "ms ==========");
            board.displayBoard();

            try {
                Thread.sleep(TICK_MS);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("--- FIN DE LA SIMULATION (Total ticks: " + tickCount + ") ---");
        if (tickCount >= maxTicks) {
            System.out.println("Arrêt forcé : simulation trop longue.");
        }
    }

    public static void applyEvolutions(Board board) {
        for (Tower t : board.getTowers()) {
            boolean ok = t.applyNextEvolution();
            if (ok) {
                System.out.println("  [" + t.getClass().getSimpleName()
                    + "] Evolution appliquée : " + t.getLastAppliedEvolution().getName());
            }
        }
    }

    public static void revertEvolutions(Board board) {
        for (Tower t : board.getTowers()) {
            Evolution last = t.getLastAppliedEvolution();
            boolean ok = t.removeLastEvolution();
            if (ok && last != null) {
                System.out.println("  [" + t.getClass().getSimpleName()
                    + "] Evolution retirée : " + last.getName());
            }
        }
    }

    public static void displayEvolutions(Board board) {
        for (Tower t : board.getTowers()) {
            List<Evolution> applied = t.getAppliedEvolutions();
            String evos = applied.isEmpty() ? "aucune"
                : applied.stream().map(Evolution::getName).collect(Collectors.joining(", "));
            System.out.println("  [" + t.getClass().getSimpleName() + "] Evolutions actives : " + evos);
        }
    }
}