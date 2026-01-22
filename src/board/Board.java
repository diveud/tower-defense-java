package board;

import util.Position;

public abstract class Board {

    protected int width;
    protected int height;
    private Cell[][] grid;

    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Cell[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Cell(new Position(x, y), CellType.LAND);
            }
        }
    } 

    public Cell getCell(Position pos) {
        if (!isPositionValid(pos)) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        return this.grid[pos.getX()][pos.getY()];
    }

    public abstract void displayBoard();

    public void placeTower(Tower t, Position pos) {
        if (!isPositionValid(pos)) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        Cell cell = getCell(pos);
        if (cell.getType() != CellType.LAND) {
            throw new IllegalArgumentException("Tower can only be placed on LAND cell");
        }
        cell.addTower(t);
    }

    public boolean isPositionValid(Position pos) {
        return pos.getX() >= 0 && pos.getX() < width && pos.getY() >= 0 && pos.getY() < height;
    }
}