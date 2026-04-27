package balloon;

import java.util.List;
import util.Direction;
import util.Position;
import util.WrongModeException;

public abstract class Balloon {
    /** Position x */
    protected double x;

    /** Position y */
    protected double y;

    /** Initial speed of this Balloon*/
    protected double baseSpeed;

    /** Current hp of this Balloon*/
    protected int hp;

    /** Next index of this Balloon's path*/
    protected int pathIndex;

    /** An int freeze timer if ever this Balloon get frozen*/
    protected int freezeTimer;

    /** An int slow timer if ever this Balloon get slowed*/
    protected int slowTimer;

    /** A slow Coefficient*/
    protected double slowFactor;

    /** This balloon direction, null for Mode1*/
    protected Direction direction;


    /**
     * Create a Balloon at the given position with specified hp and speed (Mode 1)
     * @param position , the starting position of the balloon
     * @param hp , the health points of the balloon
     * @param speed , the speed of the balloon
     */
    public Balloon(Position position, int hp, double speed) {
        this.x = position.getX();
        this.y = position.getY();
        this.baseSpeed = speed;
        this.hp = hp;
        this.pathIndex = 0;
        this.freezeTimer = 0;
        this.slowTimer = 0;
        this.slowFactor = 1.0;
        this.direction = null;
    }

    /**
     * Create a Balloon at the given position with specified hp, speed and direction (Mode 2)
     * @param position , the starting position of the balloon
     * @param hp , the health points of the balloon
     * @param speed , the speed of the balloon
     * @param direction , the direction of movement
     */
    public Balloon(Position position, int hp, double speed, Direction direction) {
        this(position, hp, speed);
        this.direction = direction;
    }

    /**
     * Move the balloon along the given path (Mode 1)
     * @param paths , the list of positions representing the path
     * @throws WrongModeException if the balloon is in Mode 2
     */
    public void move(List<Position> paths) throws WrongModeException {
        if (this.direction != null) {
            throw new WrongModeException("This methode cannot be called in Mode 2, please remove the argument.");
        }

        if (pathIndex >= paths.size() - 1) {
            return;
        }

        Position target = paths.get(pathIndex + 1);
        double targetX = target.getX();
        double targetY = target.getY();

        double dx = targetX - this.x;
        double dy = targetY - this.y;

        double distance = Math.sqrt(dx * dx + dy * dy);
        double currentSpeed = getEffectiveSpeed();

        if (distance <= currentSpeed) {
            this.x = targetX;
            this.y = targetY;
            this.pathIndex++;
        } else {
            this.x += (dx / distance) * currentSpeed;
            this.y += (dy / distance) * currentSpeed;
        }
    }

    /**
     * Move the balloon in its direction (Mode 2)
     * @throws WrongModeException if the balloon is in Mode 1
     */
    public void move() throws WrongModeException{
        if (this.direction == null) {
            throw new WrongModeException("This methode cannot be called in Mode 1, please put a paths in argument.");
        }

        double currentSpeed = getEffectiveSpeed();

        switch (direction) {
            case RIGHT:
                this.x += currentSpeed;
                break;
            case LEFT:
                this.x -= currentSpeed;
                break;
            case DOWN:
                this.y += currentSpeed;
                break;
            case UP:
                this.y -= currentSpeed;
                break;
        }
    }

    /**
     * Checks whether the balloon has finished its path.
     * This method is valid only in Mode 1.
     *
     * @param pathSize size of the path
     * @return true if the balloon reached the end of the path
     * @throws WrongModeException if the balloon is in Mode 2
     */
    public boolean hasFinishedPath(int pathSize) throws WrongModeException {
        if (this.direction != null) {
            throw new WrongModeException("hasFinishedPath() cannot be called in Mode 2");
        }
        return this.pathIndex >= pathSize - 1;
    }

    /**
     * Check if the balloon has exited the board (Mode 2)
     * This method is valid only in Mode 2.
     *
     * @param width width of the board
     * @param height height of the board
     * @return true if the balloon exited the board
     * @throws WrongModeException if the balloon is in Mode 1
     */
    public boolean hasExitedBoard(int width, int height) throws WrongModeException{
        if (this.direction == null) {
            throw new WrongModeException("hasExitedBoard() cannot be called in Mode 1");
        }

        switch (direction) {
            case RIGHT:
                return this.x >= width;
            case LEFT:
                return this.x < 0;
            case DOWN:
                return this.y >= height;
            case UP:
                return this.y < 0;
            default:
                return false;
        }
    }
    /**
     * Freeze the Balloon for a given duration
     * @param duration , the freeze duration (in ticks)
     */
    public void freeze(int duration) {
        this.freezeTimer = duration;
    }

    /**
     * Check if the balloon is frozen
     * @return true if frozen, false otherwise
     */
    public boolean isFrozen(){
        return this.freezeTimer > 0;
    }

    /**
     * Decrement the freeze timer (called each tick)
     */
    public void decrementFreezeTimer() {
        if (this.isFrozen()) {
            this.freezeTimer--;
        }
    }

    /**
     * Slow the balloon for a given duration
     * @param duration , the duration of the slow effect (in ticks)
     * @param factor , the slow factor (0.5 = 50% speed)
     */
    public void slow(int duration, double factor){
        this.slowTimer = duration;
        this.slowFactor = factor;
    }

    /**
     * Check if the balloon is slowed
     * @return true if slowed, false otherwise
     */
    public boolean isSlowed(){
        return this.slowTimer > 0;
    }

    /**
     * Decrement the slow timer (called each tick)
     */
    public void decrementSlowTimer(){
        if (this.isSlowed()){
            this.slowTimer--;
            if(!(this.isSlowed())) {
                this.slowFactor = 1.0;
            }
        }
    }

    /**
     * Update timers (freeze and slow) - called each tick
     */
    public void updateTimers() {
        decrementFreezeTimer();
        decrementSlowTimer();
    }

    /**
     * Apply damage to the balloon
     * @param damage , the amount of damage to apply
     * @return true if the balloon is destroyed, false otherwise
     */
    public boolean takeDamage(int damage) {
        this.hp -= damage;
        return this.hp <= 0;
    }
    // Getters

    /**
     * Get the current effective speed (considering slow effect)
     * @return the effective speed
     */
    public double getEffectiveSpeed() {
        if (isSlowed()) {
            return baseSpeed * slowFactor;
        }
        return baseSpeed;
    }

    /**
     * Get the current grid position of the balloon
     * @return the position on the grid
     */
    public Position getGridPosition() {
        return new Position((int) x, (int) y);
    }

    /** 
     * @return double
     */
    public double getX() {
        return x;
    }

    /** 
     * @return double
     */
    public double getY() {
        return y;
    }

    /** 
     * @return double
     */
    public double getBaseSpeed() {
        return baseSpeed;
    }

    /** 
     * @return int
     */
    public int getHp() {
        return hp;
    }

    /** 
     * @return int
     */
    public int getPathIndex() {
        return pathIndex;
    }

    /** 
     * @return Direction
     */
    public Direction getDirection() {
        return direction;
    }

    /** 
     * @return int
     */
    public int getFreezeTimer() {
        return freezeTimer;
    }

    /** 
     * @return int
     */
    public int getSlowTimer() {
        return slowTimer;
    }

    /** 
     * @param baseSpeed
     */
    public void setBaseSpeed(double baseSpeed) {
        this.baseSpeed = baseSpeed;
    }


    /** 
     * @return String
     */
    public String toString() {
        return "Ballon(hp=" + hp + ")";
    }
}
