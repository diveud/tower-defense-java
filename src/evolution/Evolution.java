package evolution;

import tower.Tower;

/**
 * Represents an abstract evolution (upgrade) that can be applied to a Tower.
 * Evolutions can modify tower stats or change their projectiles.
 */
public abstract class Evolution {

    /** The name of the evolution */
    protected String name;

    /** The cost to purchase this evolution */
    protected int cost;

    /**
     * Create an Evolution with the given name and cost.
     * * @param name the name of the evolution
     * @param cost the purchase cost of the evolution
     */
    public Evolution(String name, int cost){
        this.name = name;
        this.cost = cost;
    }

    /**
     * Apply this evolution's effects to the specified tower.
     * Must be implemented by subclasses to define specific upgrade logic.
     * * @param tower the tower to upgrade
     */
    public abstract void apply(Tower tower);

    /**
     * Revert this evolution's effects on the specified tower.
     * Must be implemented by subclasses to remove the upgrade logic.
     * * @param tower the tower to downgrade
     */
    public abstract void revert(Tower tower);

    /**
     * Get the name of the evolution.
     * * @return the name of the evolution
     */
    public String getName(){
        return this.name;
    }

    /**
     * Get the cost of the evolution.
     * * @return the cost of the evolution
     */
    public int getCost(){
        return this.cost;
    }



}
