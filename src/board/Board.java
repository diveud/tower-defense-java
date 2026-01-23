package board;

import balloon.Balloon;
import util.CellType;
import util.Position;

import java.util.ArrayList;

public abstract class Board {

    // Board dimensions
    protected int width;
    protected int height;
    // array representing the grid of Cells
    private final Cell[][] grid;

    // List of Balloon present on the board
    private final ArrayList<Balloon> balloons;

    /**
     * Create a Board with given width and height, all Cells are initialized as LAND
     * @param width , the width of the board
     * @param height , the height of the board
     */
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Cell[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Cell(new Position(x, y), CellType.LAND);
            }
        }
        this.balloons = new ArrayList<>();
    }

    /**
     * Get the Cell at a given position
     * @param pos , the position of the cell
     * @return the Cell at the given position
     */
    public Cell getCell(Position pos) {
        if (!isPositionValid(pos)) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        return this.grid[pos.getX()][pos.getY()];
    }

    /**
     * Display the board in the console
     */
    public void displayBoard() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Cell cell = grid[x][y];
                cell.display();
            }
            System.out.println();
        }
    }

    /**
     * Check if a given position is valid on the board
     * @param pos , the position to check
     * @return true if the position is valid, false otherwise
     */
    public boolean isPositionValid(Position pos) {
        return pos.getX() >= 0 && pos.getX() < width && pos.getY() >= 0 && pos.getY() < height;
    }

    /**
     * Add a Balloon to the board
     * @param balloon , the balloon to add
     */
    public void addBalloon(Balloon balloon) {
        this.balloons.add(balloon);
    }

    /**
     * Remove a Balloon from the board
     * @param balloon , the balloon to remove
     */
    public void removeBalloon(Balloon balloon) {
        this.balloons.remove(balloon);
    }

    /**
     * Get the list of Balloons present on the board
     * @return the list of Balloons
     */
    public ArrayList<Balloon> getBalloons() {
        return balloons;
    }
}