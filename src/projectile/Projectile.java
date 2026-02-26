package projectile;

import balloon.Balloon;
import board.Board;
import util.Position;

/**
 * Represents an abstract projectile fired by a tower.
 * Handles the physical movement towards a target and the impact logic.
 */
public class Projectile {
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
}
