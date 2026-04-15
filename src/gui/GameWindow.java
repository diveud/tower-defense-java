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
}