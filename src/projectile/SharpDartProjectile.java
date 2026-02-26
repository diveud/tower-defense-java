package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a sharp dart projectile fired by a Gorilla tower.
 * This projectile travels faster than standard darts towards a single target
 * and deals direct damage upon impact.
 */
public class SharpDartProjectile extends Projectile {

    /**
     * Create a SharpDartProjectile at the given starting position.
     * The sharp dart has a fixed flight speed of 3.0 (faster than standard projectiles).
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this sharp dart
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public SharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 3.0);
    }

    /**
     * Trigger the impact effect upon reaching the target.
     * The sharp dart deals its damage exclusively to its tracked target.
     * * @param balloons the full list of balloons currently on the board (ignored by single-target projectiles)
     */
    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette pointue : impact sur le ballon ! (" + damage + " dégâts)");
    }
}
