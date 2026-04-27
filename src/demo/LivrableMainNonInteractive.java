package demo;

import game.action.PlaceTowerAction;
import tower.*;
import util.Position;
import java.util.Random;

public abstract class LivrableMainNonInteractive extends LivrableMainFinal {

    private final Random random = new Random();

    protected void playerTurn(int manche) {
        System.out.println("\n===== Step 1 : Bot plays (Completely Random) =====");
        System.out.println(" ROUND: " + manche + " | MONEY: $" + player.getMoney() + " | LIVES: " + player.getLives());

        boolean playing = true;
        int actionCount = 0;

        while (playing && actionCount < 15) {
            int choice = random.nextInt(12);
            actionCount++;

            if (choice == 0) {
                System.out.println(">> [Choice 0] Bot decided to start the round!");
                playing = false;
            } else if (choice == 1) {
            } else if (choice >= 2 && choice <= 8) {
                handleRandomBuy(choice);
            } else if (choice == 9) {
                System.out.println(">> [Choice 9] Bot attempts to upgrade a tower...");
                manager.applyEvolution();
            } else if (choice == 10) {
                System.out.println(">> [Choice 10] Bot attempts to downgrade a tower...");
                manager.revertEvolution();
            } else if (choice == 11) {
                System.out.println(">> [Choice 11] Bot attempts to sell a tower...");
                manager.sellTower();
            }
        }

        if (playing) {
            System.out.println(">> Bot clicked too much, round starting automatically!");
        }

        manager.displayEvolutions();
    }

    private void handleRandomBuy(int choice) {
        int cost = 0;
        String name = "";
        switch (choice) {
            case 2: cost = 400; name = "IceTower"; break;
            case 3: cost = 500; name = "SlowTower"; break;
            case 4: cost = 600; name = "BombTower"; break;
            case 5: cost = 200; name = "MonkeyTower"; break;
            case 6: cost = 500; name = "SniperMonkey"; break;
            case 7: cost = 1200; name = "Gorilla"; break;
            case 8: cost = 350; name = "NeedleTurret"; break;
        }

        if (!player.canAfford(cost)) {
            System.out.println(">> [Choice " + choice + "] Bot wants to buy " + name + " but is too poor ($" + cost + ").");
            return;
        }

        int x = random.nextInt(board.getWidth());
        int y = random.nextInt(board.getHeight());
        Position pos = new Position(x, y);

        if (board.isPositionValid(pos) && board.getCell(pos).isBuildable() && !board.hasTower(x, y)) {
            player.spendMoney(cost);
            Tower t = null;
            switch (choice) {
                case 2: t = new IceTower(pos); break;
                case 3: t = new SlowTower(pos); break;
                case 4: t = new BombTower(pos); break;
                case 5: t = new MonkeyTower(pos); break;
                case 6: t = new SniperMonkey(pos); break;
                case 7: t = new Gorilla(pos); break;
                case 8: t = new NeedleTurret(pos); break;
            }
            new PlaceTowerAction(board, t).execute();
            System.out.println(">> [Choice " + choice + "] Bot BOUGHT " + name + " at (" + x + "," + y + ")!");
        } else {
            System.out.println(">> [Choice " + choice + "] Bot tried to place " + name + " at (" + x + "," + y + ") but cell is occupied/invalid!");
        }
    }
}