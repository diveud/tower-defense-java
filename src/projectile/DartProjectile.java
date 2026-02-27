package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a standard dart projectile fired by basic towers (e.g., MonkeyTower).
 * This projectile travels towards a single target and deals direct damage upon impact.
 */
public class DartProjectile extends DirectProjectile {

    /**
     * Create a DartProjectile at the given starting position.
     * The dart has a fixed flight speed of 2.0.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the balloon targeted by this dart
     * @param damage   the amount of damage inflicted on the target balloon
     */
    public DartProjectile(Position startPos, Balloon target, int damage){

        super(startPos,target,damage,2.0, "Fléchette");
    }



}
