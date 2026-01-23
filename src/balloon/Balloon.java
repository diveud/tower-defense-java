package balloon;

import util.Position;

import java.util.List;

public abstract class Balloon {
    protected double x;
    protected double y;
    protected int speed;
    protected int hp;
    protected int pathIndex;
    protected int freezeTimer;

    /**
     * Create a Balloon at the given position with specified hp and speed
     * @param position , the starting position of the balloon
     * @param hp , the health points of the balloon
     * @param speed , the speed of the balloon
     */
    public Balloon(Position position, int hp, int speed) {
        this.x = position.getX();
        this.y = position.getY();
        this.speed = speed;
        this.hp = hp;
        this.pathIndex = 0;
    }

    /**
     * Move the balloon along the given path
     * @param paths , the list of positions representing the path
     */
    public void move(List<Position> paths) {
        if (pathIndex >= paths.size() - 1) {
            return;
        }

        Position target = paths.get(pathIndex + 1);
        double targetX = target.getX();
        double targetY = target.getY();

        double dx = targetX - this.x;
        double dy = targetY - this.y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= this.speed) {
            this.x = targetX;
            this.y = targetY;

            this.pathIndex++;
        } else {
            this.x += (int) ((dx / distance) * this.speed);
            this.y += (int) ((dy / distance) * this.speed);
        }
    }

    /** Move the balloon by given x and y offsets
     * @param x , the x offset
     * @param y , the y offset
     */
    public void move(int x, int y) {
        this.x += x;
        this.y += y;
    }

    public boolean hasFinishedPath(int pathSize){
        return this.pathIndex >= pathSize - 1;
    }

    public boolean hasFinished(int width){
        return this.x >= width;
    }
    /**
     * Freeze the balloon for a given duration
     * @param duration , the duration to freeze the balloon
     */
    public void freeze(int duration) {
        this.freezeTimer = duration;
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

    // Get the current grid position of the balloon
    public Position getGridPosition() {
        return new Position((int)x, (int)y);
    }
}
