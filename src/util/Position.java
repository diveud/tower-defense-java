package util;

public class Position {

    // Coordinates
    private final int x;
    private final int y;

    /**
     * Create a Position with given x and y coordinates
     * @param x , the x coordinate
     * @param y , the y coordinate
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Return x coordinate
    public int getX() {
        return x;
    }

    // Return y coordinate
    public int getY() {
        return y;
    }

    /**
     * Calculate the distance between this position and another position
     * @param p , the other position
     * @return the distance between the two positions
     */
    public double distance(Position p) {
        return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
    }

    // String representation of the position
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    // Check if two positions are equal
    public boolean equals(Object o) {
        if (!(o instanceof Position)) {
            return false;
        }
        Position other = (Position) o;
        return this.x == other.x && this.y == other.y;
    }
}