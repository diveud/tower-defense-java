package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a very sharp dart projectile fired by a SniperMonkey tower.
 * This projectile travels extremely fast towards a single target
 * and deals heavy direct damage upon impact.
 */
public class VerySharpDartProjectile extends Projectile {

    /**
     * Create a VerySharpDartProjectile at the given starting position.
     * The very sharp dart has a fixed, extremely high flight speed of 6.0
     * to simulate a sniper's bullet.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this projectile
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public VerySharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 6.0);
    }

    /**
     * Trigger the impact effect upon reaching the target.
     * The very sharp dart deals its heavy damage exclusively to its tracked target.
     * * @param balloons the full list of balloons currently on the board (ignored by single-target projectiles)
     */
    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette de sniper : impact fatal ! (" + damage + " dégâts)");
    }
}