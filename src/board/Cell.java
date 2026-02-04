package board;

import util.CellType;
import util.Position;

public class Cell {
    // Cell's actual emplacement
    private final Position pos;
    // Type of this Cell, can be PATH or LAND
    private CellType type;
    // List of Towers that are present in this Cell
    //private ArrayList<Tower> towers;

    // Create a Cell with a given position/type, towers and balloons are set empty
    public Cell(Position pos, CellType type) {
        this.pos = pos;
        this.type = type;
        //this.towers = new ArrayList<>();
    }

    /**
     * Get this Cell Position
     *
     * @return this.pos
     */
    public Position getPos() {
        return this.pos;
    }

    /**
     * Get this Cell Type
     *
     * @return this.type
     */
    public CellType getType() {
        return this.type;
    }

    /**
     * Set this Cell Type
     *
     * @param type , the new type
     */
    public void setType(CellType type) {
        this.type = type;
    }

//    /**
//     * Get this Cell Position
//     *
//     * @return this.towers
//     */
//    public ArrayList<Tower> getTowers() {
//        return this.towers;
//    }
//
//    /**
//     * Set a tower t in this Cell
//     *
//     * @param t , the added tower
//     */
//    public addTower(Tower t) {
//        this.towers.add(t);
//    }
//
//    /**
//     * Remove the tower t from this Cell
//     *
//     * @param t , the removed tower
//     */
//    public removeTower(Tower t) {
//        this.towers.remove(t);
//    }

    /**
     * Tells you if a tower is buildable or not,
     * a tower is only buildable on LAND
     *
     * @return true if this Cell Type is LAND, false if not
     */
    public boolean isBuildable() {
        return this.getType() != CellType.PATH;
    }

    /**
     * Comapre Cell with another object
     *
     * @param o , the other
     * @return true if o is a cell with the same position and the same type
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cell)) {
            return false;
        }
        Cell obj = (Cell) o;
        return this.pos.equals(obj.pos) && this.type == obj.type;
    }

    @Override
    public int hashCode() {
        return pos.hashCode() + type.hashCode();
    }


    /**
     * Print a graphic visualisation of this Cell
     */
    public void display() {
        String cell;
        if (this.isBuildable()) {
            cell = "| . |";
        } else {
            cell = "| X |";
        }
        System.out.print(cell);
    }
}