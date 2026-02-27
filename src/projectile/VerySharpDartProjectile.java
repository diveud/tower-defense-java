package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a very sharp dart projectile fired by a SniperMonkey tower.
 * This projectile travels extremely fast towards a single target
 * and deals heavy direct damage upon impact.
 */
public class VerySharpDartProjectile extends DirectProjectile {

    /**
     * Create a VerySharpDartProjectile at the given starting position.
     * The very sharp dart has a fixed, extremely high flight speed of 6.0
     * to simulate a sniper's bullet.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this projectile
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public VerySharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 6.0, "Fléchette de sniper");
    }


}