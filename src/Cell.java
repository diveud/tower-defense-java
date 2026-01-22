import java.util.ArrayList;
import java.util.List;

import util.CellType;

public class Cell{

    private Position pos;

    private CellType type; 

    private ArrayList<Tower> towers;

    private ArrayList<Balloons> balloons;

    public Cell(Position pos, CellType type){
        this.pos = pos;
        this.type = type;
        this.towers = new ArrayList<>();
        this.balloons = new ArrayList<>();
    }

    public Position getPos() {
        return this.pos;
    }

    public CellType getType() {
        return this.type;
    }

    public ArrayList<Tower> getTowers() {
        return this.towers;
    }

    public ArrayList<Balloons> getBalloons() {
        return this.balloons;
    }

    public addTower(Tower t){
        this.towers.add(t);
    }
}