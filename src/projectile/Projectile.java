package projectile;

import balloon.Balloon;
import board.Board;
import util.Position;

import java.util.List;

/**
 * Represents an abstract projectile fired by a tower.
 * Handles the physical movement towards a target and the impact logic.
 */
public abstract class Projectile {
    /** Current x coordinate of the projectile */
    protected double x;

    /** Current y coordinate of the projectile */
    protected double y;

    /** The target balloon this projectile is tracking */
    protected Balloon target;

    /** The flight speed of the projectile */
    protected double speed;

    /** The amount of damage this projectile deals upon impact */
    protected int damage;

    /** Flag indicating whether the projectile has reached its target */
    protected boolean hasHitTarget;

    /**
     * Create a Projectile at the given starting position.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this projectile
     * @param damage   the level of damage it will inflict on the balloon
     * @param speed    the speed at which the projectile travels per tick
     */
    public Projectile(Position startPos, Balloon target, int damage, double speed) {
        this.x = startPos.getX();
        this.y = startPos.getY();
        this.target = target;
        this.damage = damage;
        this.speed = speed;
        this.hasHitTarget = false;
    }

    /**
     * Check if the projectile has successfully hit its target.
     * * @return true if the target has been hit, false otherwise
     */
    public void move(List<Balloon> balloons){
        if (hasHitTarget || target == null) return;
        double dx = target.getX() - this.x;
        double dy = target.getY() - this.y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= speed) {
            this.x = target.getX();
            this.y = target.getY();
            this.hit(balloons);
            this.hasHitTarget = true;
        } else {
            this.x += (dx / distance) * speed;
            this.y += (dy / distance) * speed;
        }
    }


    /**
     * The specific action applied when the projectile hits its destination.
     * Must be implemented by subclasses to define single-target or area-of-effect damage.
     * * @param balloons the full list of balloons to allow for area-of-effect (AoE) logic
     */
    protected abstract void hit(List<Balloon> balloons);

    /**
     * L'effet spécifique à appliquer lors de l'impact (dégâts, explosion, etc.)
     */
    public boolean hasHit(){
        return hasHitTarget;
    }

}
