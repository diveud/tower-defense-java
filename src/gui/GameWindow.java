package gui;

import board.Board;
import player.Player;
import tower.MonkeyTower;
import tower.BombTower;
import tower.NeedleTurret;
import tower.SniperMonkey;

import javax.swing.*;
import java.awt.*;

/**
 * Main window
 * 
 * Based on:
 * https://docs.oracle.com/javase/tutorial/uiswing/examples/components/TopLevelDemoProject/src/components/TopLevelDemo.java
 * https://docs.oracle.com/javase/tutorial/uiswing/examples/components/FrameDemoProject/src/components/FrameDemo.java
 * https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ButtonDemoProject/src/components/ButtonDemo.java
 * https://www.jmdoudoux.fr/java/dej/chap-swing.htm
 */
public class GameWindow {

    // window parts
    private JFrame     frame;
    private BoardPanel boardPanel;
    private InfoPanel  infoPanel;

    // util
    private final Board  board;
    private final Player player;
    private int currentWave = 1;

    /**
     * main
     * @param board  game board
     * @param player player
     */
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
    private JPanel buildTowerPanel() {

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.setBackground(new Color(50, 50, 50));
        panel.setPreferredSize(new Dimension(160, 0));

        JButton btnMonkey = makeButton("Monkey (200$)",200);
        JButton btnBomb = makeButton("Bomb (300$)",300);
        JButton btnNeedle = makeButton("Needle (150$)",150);
        JButton btnSniper = makeButton("Sniper (350$)",350);

        panel.add(btnMonkey);
        panel.add(btnBomb);
        panel.add(btnNeedle);
        panel.add(btnSniper);

        return panel;
    }

    /**
     * make button
     * @param label button text
     * @param cost  price
     * @return button
     */
    private JButton makeButton(String label, int cost) {

        JButton button = new JButton(label);
        button.setBackground(new Color(70, 70, 70));
        button.setForeground(Color.WHITE);

        button.addActionListener(e -> {
            if (player.spendMoney(cost)){
                System.out.println("Tour achetée! Argent restant : " + player.getMoney());
                infoPanel.update(player, currentWave);
            }else{
                System.out.println("Pas assez d'argent!");
            }
        });
        return button;
    }

    /**
     * game loop
     * @param delayMs ticks
     */
    public void startGameLoop(int delayMs) {

        // voir utilisation site oracle
        Timer gameTimer = new Timer(delayMs, e -> {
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
}