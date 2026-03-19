package demo;

import board.Board;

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
}