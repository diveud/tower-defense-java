package gui;

import board.*;
import balloon.Balloon;
import tower.Tower;
import util.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Draws the game board
 *
 * Based on:
 * https://docs.oracle.com/javase/tutorial/uiswing/painting/index.html
 * https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html
 * https://www.jmdoudoux.fr/java/dej/chap-swing.htm 
 */
public class BoardPanel extends JPanel {

    // cell size
    private static final int CELL_SIZE = 40;

    // cell colour
    private static final Color COLOR_LAND = new Color(34, 139, 34);
    private static final Color COLOR_PATH = new Color(128, 128, 128);   
    private static final Color COLOR_GRID = Color.DARK_GRAY;

    // Entity color
    private static final Color COLOR_TOWER = Color.BLACK;
    private static final Color COLOR_BALLOON_RED = Color.RED;
    private static final Color COLOR_BALLOON_BLUE = Color.BLUE;
    private static final Color COLOR_BALLOON_GREEN = Color.GREEN;

    private Board board;

    /**
     * Draws the board
     * @param board game board
     */
    public BoardPanel(Board board) {
        this.board = board;

        // real board size
        int panelWidth  = board.getWidth() * CELL_SIZE;
        int panelHeight = board.getHeight() * CELL_SIZE;
        setPreferredSize(new Dimension(panelWidth, panelHeight));
    }

    /**
     * draw component
     * @param g graphics
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);
        drawTowers(g);
        drawBalloons(g);
    }

    /**
     * draws cells
     * voir utilisation g.fillRect() et g.drawRect().
     */
    private void drawGrid(Graphics g) {
        int width  = board.getWidth();
        int height = board.getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {

                Cell cell = board.getCell(new Position(x, y));

                if (cell.getType() == CellType.PATH){
                    g.setColor(COLOR_PATH);
                }else{
                    g.setColor(COLOR_LAND);
                }

                g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                g.setColor(COLOR_GRID);
                g.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    
    /**
     * draw towers
     *
     */
    private void drawTowers(Graphics g) {
        ArrayList<Tower> towers = board.getTowers();
        int margin = CELL_SIZE / 4;
        int towerSize = CELL_SIZE / 2;

        for (Tower tower : towers){
            Position pos = tower.getPos();
            int px = pos.getX() * CELL_SIZE + margin;
            int py = pos.getY() * CELL_SIZE + margin;

            g.setColor(COLOR_TOWER);
            g.fillRect(px, py, towerSize, towerSize);
            g.setColor(Color.WHITE);
            g.drawString(tower.getClass().getSimpleName().substring(0, 1), px + towerSize / 4, py + towerSize - 2);
        }
    }

    
    /**
     * draw balloons
     *
     * @param g graphics
     */
    private void drawBalloons(Graphics g) {
        ArrayList<Balloon> balloons = board.getBalloons();
        int balloonSize = CELL_SIZE / 2; 

        for (Balloon balloon : balloons) {
            int px = (int)(balloon.getX() * CELL_SIZE + (CELL_SIZE / 2) - (balloonSize / 2));
            int py = (int)(balloon.getY() * CELL_SIZE + (CELL_SIZE / 2) - (balloonSize / 2));

            String className = balloon.getClass().getSimpleName().toLowerCase();
            if (className.contains("red")){
                g.setColor(COLOR_BALLOON_RED);
            }else if (className.contains("blue")) {
                g.setColor(COLOR_BALLOON_BLUE);
            }else{
                g.setColor(COLOR_BALLOON_GREEN);
            }

            g.fillOval(px, py, balloonSize, balloonSize);
            g.setColor(Color.BLACK);
            g.drawOval(px, py, balloonSize, balloonSize);
        }
    }


    /**
     * update board
     * @param board new board
     */
    public void update(Board board) {
        this.board = board;
        repaint();
    }
}