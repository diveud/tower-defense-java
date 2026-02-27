package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a bomb projectile fired by a BombTower.
 * Unlike regular projectiles, the bomb deals area-of-effect (AoE) damage
 * to all balloons within its blast radius upon impact.
 */
public class BombProjectile extends AOEProjectile{


    /**
     * Create a BombProjectile at the given starting position.
     * The bomb has a fixed flight speed of 1.5.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the primary balloon targeted by this bomb
     * @param damage   the amount of damage inflicted on all balloons within the blast radius
     */
    public BombProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 1.5,1.5,"Bombe standard");
    }


}
