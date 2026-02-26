package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a standard dart projectile fired by basic towers (e.g., MonkeyTower).
 * This projectile travels towards a single target and deals direct damage upon impact.
 */
public class DartProjectile extends Projectile {

    /**
     * Create a DartProjectile at the given starting position.
     * The dart has a fixed flight speed of 2.0.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this dart
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public DartProjectile(Position startPos, Balloon target, int damage){

        super(startPos,target,damage,2.0);
    }

    /**
     * Trigger the impact effect upon reaching the target.
     * The dart deals its damage exclusively to its tracked target.
     * * @param balloons the full list of balloons currently on the board (ignored by single-target projectiles)
     */
    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette : impact sur le ballon ! (" + damage + " dégâts)");
    }

}
