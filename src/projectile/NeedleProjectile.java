package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a needle projectile fired by a NeedleTurret.
 * This projectile travels faster than a standard dart towards a single target
 * and deals direct damage upon impact.
 */
public class NeedleProjectile extends DirectProjectile {

    /**
     * Create a NeedleProjectile at the given starting position.
     * The needle has a fixed flight speed of 2.5 (slightly faster than a dart).
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this needle
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public NeedleProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 2.5, "Aiguille");
    }

}
