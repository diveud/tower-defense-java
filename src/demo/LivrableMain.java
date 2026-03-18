package demo;

import board.Board;

public class LivrableMain {

    
    public static void lancerSimulation(Board board) {
        System.out.println("\n--- DÉBUT DE LA SIMULATION ---");
        board.displayBoard();

        int tickCount = 0;
        int maxTicks = 10000; 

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