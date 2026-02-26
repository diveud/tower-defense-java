package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a needle projectile fired by a NeedleTurret.
 * This projectile travels faster than a standard dart towards a single target
 * and deals direct damage upon impact.
 */
public class NeedleProjectile extends Projectile {

    /**
     * Create a NeedleProjectile at the given starting position.
     * The needle has a fixed flight speed of 2.5 (slightly faster than a dart).
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this needle
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public NeedleProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 2.5);
    }

    /**
     * Trigger the impact effect upon reaching the target.
     * The needle deals its damage exclusively to its tracked target.
     * * @param balloons the full list of balloons currently on the board (ignored by single-target projectiles)
     */
    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Aiguille : impact sur le ballon ! (" + damage + " dégâts)");
    }
}
