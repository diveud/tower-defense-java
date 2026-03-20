package evolution;

import tower.Tower;

public abstract class Evolution {

    protected String name;

    protected int cost;

    public Evolution(String name, int cost){
        this.name = name;
        this.cost = cost;
    }

    public abstract void apply(Tower tower);

    public abstract void revert(Tower tower);

    public String getName(){
        return this.name;
    }

    public int getCost(){
        return this.cost;
    }



}
