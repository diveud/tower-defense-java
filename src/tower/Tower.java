package tower;
import evolution.Evolution;
import projectile.Projectile;
import balloon.Balloon;
import util.Position;
import java.util.ArrayList;
import java.util.List;

public abstract class Tower {

    /** Position of the tower on the grid */
    protected Position pos;

    /** Range of the tower (-1 = infinite) */
    protected double range;

    /** Delay in ticks between shots */
    protected int cadence;

    /** Cost to buy this tower */
    protected int cost;

    /** Damage dealt by this tower's projectile */
    protected int damage;

    /** Ticks remaining before the tower can fire again (0 = ready) */
    protected int cooldown;

    protected List<Evolution> availableEvolutions = new ArrayList<>();
    protected List<Evolution> appliedEvolutions = new ArrayList<>();

    /**
     * Create a Tower at the given position with the given attributes.
     * @param pos     position on the grid
     * @param range   firing range (-1 = infinite)
     * @param cadence delay in ticks between shots
     * @param cost    purchase cost
     * @param damage  projectile damage level
     */
    public Tower(Position pos, double range, int cadence, int cost, int damage) {
        this.pos = pos;
        this.range = range;
        this.cadence = cadence;
        this.cost = cost;
        this.damage = damage;
        this.cooldown = 0;
    }

    /**
     * Advance the tower logic by one tick: decrement cooldown or fire.
     * @param balloons all balloons currently on the board
     * @param time     current tick number (for log messages)
     * @return a Projectile if the tower shot, null if not
     */
    public Projectile tick(List<Balloon> balloons, int time) {
        if (cooldown > 0) {
            cooldown--;
            return null;
        }

        List<Balloon> inRange = getBalloonsInRange(balloons);
        Balloon target = getMostAdvanced(inRange);

        if (target != null) {
            cooldown = cadence;
            return action(target, time);
        }

        return null;
    }

    /**
     * The specific action of the tower (shot, freeze, slow...)
     * @param target the chosen target
     * @return the projectile if needed (freezing doesn't need a projectile)
     */
    public abstract Projectile action(Balloon target,int time);

    /**
     * Filter the given balloon list to those within this tower's range.
     * If range == -1, all balloons are returned.
     * @param allBalloons full balloon list
     * @return balloons within range
     */
    protected List<Balloon> getBalloonsInRange(List<Balloon> allBalloons) {
        if (range < 0) {
            return new ArrayList<>(allBalloons);
        }
        List<Balloon> inRange = new ArrayList<>();
        for (Balloon b : allBalloons) {
            if (distanceTo(b) <= range) {
                inRange.add(b);
            }
        }
        return inRange;
    }

    /**
     * Return the most-advanced balloon in the list (closest to its path end).
     * Mode 1 (direction == null): highest pathIndex wins.
     * Mode 2: RIGHT → highest x, LEFT → lowest x, DOWN → highest y, UP → lowest y.
     * @param balloons list of candidate balloons
     * @return the most advanced balloon, or null if list is empty
     */
    protected Balloon getMostAdvanced(List<Balloon> balloons) {
        if (balloons.isEmpty()) return null;
        Balloon best = null;
        for (Balloon b : balloons) {
            if (best == null) {
                best = b;
            } else if (b.getDirection() == null) {
                if (b.getPathIndex() > best.getPathIndex()) {
                    best = b;
                }
            } else {
                switch (b.getDirection()) {
                    case RIGHT:
                        if (b.getX() > best.getX()) best = b;
                        break;
                    case LEFT:
                        if (b.getX() < best.getX()) best = b;
                        break;
                    case DOWN:
                        if (b.getY() > best.getY()) best = b;
                        break;
                    case UP:
                        if (b.getY() < best.getY()) best = b;
                        break;
                }
            }
        }
        return best;
    }

    /**
     * Euclidean distance from this tower to a balloon's current position.
     * @param b the balloon
     * @return distance in grid units
     */
    protected double distanceTo(Balloon b) {
        double dx = b.getX() - pos.getX();
        double dy = b.getY() - pos.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * tower position
     * @return position
     */
    public Position getPos() {
        return pos;
    }

    /**
     * tower cost
     * @return cost
     */
    public int getCost() {
        return cost;
    }

    /**
     * getter damage
     * @return damage
     */
    public int getDamage(){
        return this.damage;
    }

    /**
     * tower cadence
     * @return cadence
     */
    public int getCadence(){
        return this.cadence;
    }

    /**
     * tower range
     * @return range
     */
    public double getRange(){
        return this.range;
    }

    /**
     * change tower damage
     * @param d new damage
     */
    public void setDamage(int d){
        this.damage = d;
    }

    /**
     * change tower cadence 
     * @param c new cadence
     */
    public void setCadence(int c){
        this.cadence = c;
    }

    /**
     * change tower range
     * @param r range
     */
    public void setRange(double r){
        this.range = r;
    }

    /**
     * @return the list of evolutions that have been applied to this tower
     */
    public List<Evolution> getAppliedEvolutions() {
        return appliedEvolutions;
    }

    /**
     * @return the list of evolutions still available (not yet applied)
     */
    public List<Evolution> getAvailableEvolutions() {
        return availableEvolutions;
    }

    /**
     * Retrieves the most recently applied evolution to this tower
     * @return The last applied Evolution, or null if none have been applied
     */
    public Evolution getLastAppliedEvolution(){
        if (this.appliedEvolutions.isEmpty()){
            return null;
        }
        return this.appliedEvolutions.get(this.appliedEvolutions.size() - 1);
    }

    /**
     * Applies the next available evolution to this tower
     * The evolution is removed from the available list and added to the applied list
     * @return true if an evolution was successfully applied, false if no evolutions are available
     */
    public boolean applyNextEvolution(){
        if (this.availableEvolutions.isEmpty()){
            return false;
        }
        Evolution nextEvo = this.availableEvolutions.remove(0);
        nextEvo.apply(this);
        this.appliedEvolutions.add(nextEvo);
        return true;
    }

    /**
     * Reverts and removes the most recently applied evolution from this tower
     * The evolution is returned to the front of the available list
     * @return true if an evolution was successfully removed, false if no evolutions are currently applied
     */
    public boolean removeLastEvolution(){
        if (this.appliedEvolutions.isEmpty()){
            return false;
        }
        Evolution lastEvo = this.appliedEvolutions.remove(this.appliedEvolutions.size() - 1);
        lastEvo.revert(this);
        this.availableEvolutions.add(0,lastEvo);
        return true;

    }

    /**
     * Checks if there are no more evolutions available to be applied
     * @return true if the available evolutions list is empty, false otherwise
     */
    public boolean availableEvolutionsIsEmpty(){
        return this.availableEvolutions.isEmpty();
    }

}


