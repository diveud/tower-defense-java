package board;

import util.CellType;
import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BoardMode1 extends Board {

    // Random generator for path generation
    private final Random random = new Random();
    // List to store the path positions
    protected List<Position> path;

    /**
     * Create a BoardMode1 with given width and height
     * @param width , the width of the board
     * @param height , the height of the board
     */
    public BoardMode1(int width, int height) {
        super(width, height);

        initPath();
    }

    /**
     * Initialize the path from left to right edge
     */
    public void initPath(){
        this.path = new ArrayList<>();

        // Start from a random position on the left edge
        int startY = random.nextInt(this.height);
        Position current = new Position(0, startY);
        path.add(current);

        // Generate path until reaching the right edge
        while (current.getX() < this.width - 1) {
            List<Position> neighboursCell = new ArrayList<>();

            // Right (x + 1)
            addIfValid(neighboursCell, new Position(current.getX() + 1, current.getY()));
            // Top (y - 1)
            addIfValid(neighboursCell, new Position(current.getX(), current.getY()-1));
            // Bot (y + 1)
            addIfValid(neighboursCell, new Position(current.getX(), current.getY()+1));

            // If no valid neighbours, restart path generation
            if (neighboursCell.isEmpty()) {
                initPath();
                return;
            }

            // Choose a random neighbour
            current = neighboursCell.get(random.nextInt(neighboursCell.size()));
            path.add(current);
        }
        // Put path cells type to PATH
        for (Position pos : path) {
            this.getCell(pos).setType(CellType.PATH);
        }
    }

    /**
     * Add position to list if it's valid
     * @param list , the list to add to
     * @param pos , the position to check and add
     */
    private void addIfValid(List<Position> list, Position pos) {
        if (isPositionValid(pos) && !list.contains(pos) && !path.contains(pos)) {
            list.add(pos);
        }
    }

    /**
     * Get the generated path
     * @return list of Positions representing the path
     */
    public List<Position> getPath() {
        return path;
    }

}