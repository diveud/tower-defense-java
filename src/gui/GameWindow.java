package gui;

import board.Board;
import player.Player;
import tower.MonkeyTower;
import tower.BombTower;
import tower.Gorilla;
import tower.IceTower;
import tower.NeedleTurret;
import tower.SlowTower;
import tower.SniperMonkey;
import tower.Tower;
import util.Position;
import balloon.*;
import board.BoardRandom;
import java.util.Random;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameWindow {

    // window parts
    private JFrame     frame;
    private BoardPanel boardPanel;
    private InfoPanel  infoPanel;

    // util
    private final Board  board;
    private final Player player;
    private int currentWave = 1;

    private String selectedTowerType = null;
    private int selectedTowerCost = 0;

    public GameWindow(Board board, Player player) {
        this.board  = board;
        this.player = player;

        // voir utilisation site oracle
        SwingUtilities.invokeLater(() -> buildAndShowGUI());
    }


    /**
     * print window
     */
    private void buildAndShowGUI() {

        // new window
        frame = new JFrame("L2S4 Projet 2026");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        infoPanel = new InfoPanel(player);
        boardPanel = new BoardPanel(board);
        JPanel towerPanel = buildTowerPanel();

        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / 40; 
                int y = e.getY() / 40;
                Position pos = new Position(x, y);

                if (!board.isPositionValid(pos)) return;

                if (board.hasTower(x, y)) {
                    Tower t = board.getCell(pos).getTowers().get(0);
                    
                    if (!t.getAvailableEvolutions().isEmpty()) {
                        evolution.Evolution nextEvo = t.getAvailableEvolutions().get(0);
                        
                        if (player.spendMoney(nextEvo.getCost())) {
                            t.applyNextEvolution();
                            System.out.println("Évolution réussie : " + nextEvo.getName() + " !");
                            infoPanel.update(player, currentWave); 
                        } else {
                            System.out.println("Pas assez d'argent pour " + nextEvo.getName() + " (" + nextEvo.getCost() + "$)");
                        }
                    } else {
                        System.out.println("Cette tour a déjà atteint son niveau maximum.");
                    }
                    
                    selectedTowerType = null; 
                    return; 
                }

                if (selectedTowerType != null && board.getCell(pos).isBuildable()) {
                    if (player.spendMoney(selectedTowerCost)){
                        Tower t = null;
                        switch (selectedTowerType) {
                            case "Monkey": t = new MonkeyTower(pos); break;
                            case "Bomb": t = new BombTower(pos); break;
                            case "Needle": t = new NeedleTurret(pos); break;
                            case "Sniper": t = new SniperMonkey(pos); break;
                            case "Slow": t = new SlowTower(pos); break;
                            case "Ice": t = new IceTower(pos); break;
                            case "Gorilla": t = new Gorilla(pos); break;
                        }

                        if (t != null){
                            board.addTower(t);
                            board.getCell(pos).addTower(t); 
                            infoPanel.update(player, currentWave); 
                            boardPanel.repaint(); 
                            System.out.println("Tour " + selectedTowerType + " placée en " + x + "," + y);
                        }
                    }
                    selectedTowerType = null;
                } else if (selectedTowerType != null){
                    System.out.println("Placement invalide. Cliquez sur une zone vide.");
                }
            }
        });

        // group components
        frame.getContentPane().add(infoPanel,BorderLayout.NORTH);
        frame.getContentPane().add(boardPanel,BorderLayout.CENTER);
        frame.getContentPane().add(towerPanel, BorderLayout.EAST);

        frame.pack();
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }


    
    /**
     * buy tower
     *
     */
    private JPanel buildTowerPanel(){

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.setBackground(new Color(50, 50, 50));
        panel.setPreferredSize(new Dimension(160, 0));

        JButton btnMonkey = makeButton("Monkey (200$)",200, "Monkey");
        JButton btnBomb = makeButton("Bomb (300$)",300, "Bomb");
        JButton btnNeedle = makeButton("Needle (150$)",150, "Needle");
        JButton btnSniper = makeButton("Sniper (350$)",350, "Sniper");
        JButton btnSlow = makeButton("Slow (500$)", 500, "Slow");
        JButton btnIce = makeButton("Ice (400$)", 400, "Ice");
        JButton btnGorilla = makeButton("Gorilla (1200$)", 1200, "Gorilla");

        panel.add(btnMonkey);
        panel.add(btnBomb);
        panel.add(btnNeedle);
        panel.add(btnSniper);
        panel.add(btnSlow);
        panel.add(btnIce);
        panel.add(btnGorilla);

        return panel;
    }

    private JButton makeButton(String label, int cost, String type) {
        JButton button = new JButton(label);
        button.setBackground(new Color(70, 70, 70));
        button.setForeground(Color.WHITE);

        // voir doc
        button.addActionListener(e -> {
            if (player.canAfford(cost)) {
                selectedTowerType = type;
                selectedTowerCost = cost;
                System.out.println("Tour sélectionnée. Cliquez sur le plateau pour la placer.");
            } else {
                System.out.println("Pas assez d'argent.");
            }
        });
        return button;
    }

    /**
     * game loop
     * @param delayMs ticks
     */
    public void startGameLoop(int delayMs) {
        Timer gameTimer = new Timer(delayMs, null);
        
        gameTimer.addActionListener(e -> {
            if (player.isDead()) {
                gameTimer.stop(); 
                JOptionPane.showMessageDialog(frame, "Vous n'avez plus de vies.", "Défaite", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!board.hasBalloonsRemaining()) {
                if (currentWave < 10) {
                    currentWave++; 
                    board.clearProjectiles(); 
                    board.resetTickCount();
                    
                    spawnWave();
                    infoPanel.update(player, currentWave); 
                    System.out.println("--- Début de la manche " + currentWave + " ---");
                } else {
                    gameTimer.stop();
                    JOptionPane.showMessageDialog(frame, "Game Over!", "Victoire", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            board.tick();
            boardPanel.update(board);
            infoPanel.update(player, currentWave);
        });
        gameTimer.start();
    }

    /**
     * change wave
     * @param wave current wave
     */
    public void setCurrentWave(int wave) {
        this.currentWave = wave;
    }

    /**
     * New wawe
     */
    private void spawnWave() {
        if (board instanceof BoardRandom) {
            BoardRandom br = (BoardRandom) board;
            if (br.getPath().isEmpty()) return;
            
            Position startPos = br.getPath().get(0);
            Random rand = new Random();
            
            int nbBalloons = 5 + (currentWave * 5); 
            
            for (int i = 0; i < nbBalloons; i++) {
                double speed = 0.2 + rand.nextDouble() * 0.5;
                int type = rand.nextInt(3);
                Balloon b;
                switch (type) {
                    case 0: b = new L1RedBalloon(startPos, speed); break;
                    case 1: b = new L2BlueBalloon(startPos, speed); break;
                    default: b = new L4GreenBalloon(startPos, speed); break;
                }
                board.addBalloon(b);
            }
        }
    }
}