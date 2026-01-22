package util;
public class Position {

    private int x;
    private int y;

    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double distance(Position p) {
        return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
    }

    public String toString() {
        return "(" + x + "," + y + ")";
    }

    public boolean equals(Object o){
        if (! (o instanceof Position)){
            return false;
        }
        Position other = (Position) o;
        return this.x == other.x && this.y == other.y;
    }
}