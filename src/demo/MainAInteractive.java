package demo;

import balloon.*;
import board.BoardRandom;
import game.GameManager;
import game.action.Action;
import game.action.PlaceTowerAction;
import player.Player;
import tower.*;
import util.Position;
import util.listchooser.InteractiveListChooser;

import java.util.Random;

public class MainAInteractive {
    public static void main(String[] args) {
        int width = 15, height = 10;
        if (args.length >= 2) {
            width = Integer.parseInt(args[0]);
            height = Integer.parseInt(args[1]);
        }

        BoardRandom board = new BoardRandom(width, height);
        Player player = new Player();
        board.setPlayer(player);

        if (board.getPath().isEmpty()) {
            System.out.println("Erreur : Pas de chemin généré !");
            return;
        }

        InteractiveListChooser<Action> chooser = new InteractiveListChooser<>();
        GameManager manager = new GameManager(board, chooser, player);

        Random rand = new Random();
        Position startPos = board.getPath().get(0);
        int nbBalloons = 15;

        for (int manche = 1; manche <= 10; manche++) {
            System.out.println("\n=== Starting Round " + manche + " ===");
            board.displayBoard();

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

                    // VÉRIFICATION DE L'ARGENT ICI
                    if (!player.canAfford(cost)) {
                        System.out.println("  [Refusé] Vous n'avez pas assez d'argent pour acheter " + name + " ! (Coût: " + cost + "$, En banque: " + player.getMoney() + "$)");
                        continue;
                    }

                    System.out.println("Executing action : buy a new " + name + " (cost: " + cost + ")");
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

                            Action placeAction = new PlaceTowerAction(board, t);
                            placeAction.execute();

                            System.out.println("  [ACTION] " + name + " at (" + x + ", " + y + ") has been bought (money:" + oldMoney + " -> " + player.getMoney() + ")");
                        }
                    } catch (Exception e) {
                        System.out.println("Coordonnées invalides.");
                    }

                    // --- LES OPTIONS DE GESTION DES TOURS ---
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

            System.out.println("\n===== Step 2 : spawn ballons");
            for (int i = 0; i < nbBalloons; i++) {
                double speed = 1.1 + (i * 0.5);
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0: b = new L1RedBalloon(startPos, speed); break;
                    case 1: b = new L2BlueBalloon(startPos, speed); break;
                    default: b = new L4GreenBalloon(startPos, speed); break;
                }
                board.addBalloon(b);
                System.out.println("Bloon " + i + " at (" + startPos.getX() + ", " + startPos.getY() + ") speed: " + String.format("%.1f", speed) + " health: " + b.getHp());
            }
            System.out.println("Spawned " + nbBalloons + " bloons.");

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
}