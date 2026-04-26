package demo;

import game.action.Action;
import game.action.PlaceTowerAction;
import tower.*;
import util.Position;

public abstract class LivrableMainInteractive extends LivrableMainFinal {

    @Override
    protected void playerTurn(int manche) {
        System.out.println("\n===== Step 1 : player plays");
        boolean playing = true;

        while (playing) {
            System.out.println("--------------------------------------------------");
            System.out.println(" ROUND: " + manche + " | ARGENT: " + player.getMoney() + "$ | VIES: " + player.getLives());
            System.out.println("--------------------------------------------------");
            System.out.println("Which action ?");
            System.out.println("      0 - start round");
            System.out.println("      1 - view");
            System.out.println("      2 - buy a new IceTower (cost: 400)");
            System.out.println("      3 - buy a new SlowTower (cost: 500)");
            System.out.println("      4 - buy a new BombTower (cost: 600)");
            System.out.println("      5 - buy a new MonkeyTower (cost: 200)");
            System.out.println("      6 - buy a new SniperMonkey (cost: 500)");
            System.out.println("      7 - buy a new Gorilla (cost: 1200)");
            System.out.println("      8 - buy a new NeedleTurret (cost: 350)");
            System.out.println("      9 - upgrade a tower");
            System.out.println("     10 - downgrade a tower (refund)");
            System.out.println("     11 - sell a tower");
            System.out.print("            choice ?\n");

            int choice = -1;
            try {
                choice = util.listchooser.util.Input.readInt();
            } catch (Exception e) {
                System.out.println("Entrée invalide.");
                continue;
            }

            if (choice == 0) {
                playing = false;
                System.out.println("No more action");
            } else if (choice == 1) {
                board.displayBoard();
            } else if (choice >= 2 && choice <= 8) {
                handleBuyAction(choice);
            } else if (choice == 9) {
                System.out.println("Executing action : upgrade a tower");
                manager.applyEvolution();
            } else if (choice == 10) {
                System.out.println("Executing action : downgrade a tower");
                manager.revertEvolution();
            } else if (choice == 11) {
                System.out.println("Executing action : sell a tower");
                manager.sellTower();
            }
        }
    }

    private void handleBuyAction(int choice) {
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
            System.out.println("  [Refusé] Vous n'avez pas assez d'argent pour acheter " + name + " ! (Coût: " + cost + "$, En banque: " + player.getMoney() + "$)");
            return;
        }

        try {
            System.out.print("x ? ");
            int x = util.listchooser.util.Input.readInt();
            System.out.print("y ? ");
            int y = util.listchooser.util.Input.readInt();

            Position pos = new Position(x, y);
            if (!board.isPositionValid(pos)) {
                System.out.println("Position en dehors du plateau !");
            } else if (!board.getCell(pos).isBuildable() || board.hasTower(x, y)) {
                System.out.println("Impossible de construire ici (chemin ou case occupée) !");
            } else {
                int oldMoney = player.getMoney();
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
                System.out.println("  [ACTION] " + name + " at (" + x + ", " + y + ") has been bought (money:" + oldMoney + " -> " + player.getMoney() + ")");
            }
        } catch (Exception e) {
            System.out.println("Coordonnées invalides.");
        }
    }
}