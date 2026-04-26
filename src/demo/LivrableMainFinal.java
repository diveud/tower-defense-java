package demo;

import board.Board;
import game.GameManager;
import player.Player;

public abstract class LivrableMainFinal {

    protected Board board;
    protected Player player;
    protected GameManager manager;

    public void startGame(String[] args) {
        int width = 15, height = 10;
        if (args.length >= 2) {
            width = Integer.parseInt(args[0]);
            height = Integer.parseInt(args[1]);
        }

        initBoard(width, height);

        if (board == null) {
            System.out.println("Erreur : Le plateau n'a pas été initialisé par l'enfant !");
            return;
        }

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println("\n=== Starting Round " + manche + " ===");
            board.displayBoard();

            playerTurn(manche);

            System.out.println("\n===== Step 2 : spawn ballons");
            spawnBalloons();

            System.out.println("\n===== Step 3 : ballons run");
            int ticks = 0;
            while (board.hasBalloonsRemaining() && ticks < 20000) {
                board.tick();
                ticks++;
                if (player.isDead()) {
                    System.out.println("\n*** GAME OVER ! Les ballons ont détruit votre base ! ***");
                    break;
                }
            }

            if (!player.isDead()) {
                System.out.println("Round cleared!");
                System.out.println("Money after round: " + player.getMoney());
                System.out.println("Lives after round: " + player.getLives());
            } else {
                break;
            }

            board.clearBalloons();
            board.clearProjectiles();
            board.resetTickCount();
        }
        System.out.println("\n=== FIN DE LA PARTIE ===");
    }

    protected abstract void initBoard(int width, int height);
    protected abstract void playerTurn(int manche);
    protected abstract void spawnBalloons();
}