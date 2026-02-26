package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

/**
 * Represents a bomb projectile fired by a BombTower.
 * Unlike regular projectiles, the bomb deals area-of-effect (AoE) damage
 * to all balloons within its blast radius upon impact.
 */
public class BombProjectile extends Projectile{

    /** The radius of the explosion in grid cells */
    private static final double BLAST_RADIUS = 1.5;

    /**
     * Create a BombProjectile at the given starting position.
     * The bomb has a fixed flight speed of 1.5.
     * * @param startPos the initial position of the projectile (usually the tower's position)
     * @param target   the primary balloon targeted by this bomb
     * @param damage   the amount of damage inflicted on all balloons within the blast radius
     */
    public BombProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 1.5);
    }

    /**
     * Trigger the explosion effect upon reaching the target.
     * Calculates the distance to all balloons on the board and damages
     * those that are within the blast radius.
     * * @param balloons the full list of balloons currently on the board
     */
    @Override
    protected void hit(List<Balloon> balloons) {
        System.out.println("-> BOUM ! Explosion à la position (" + String.format("%.1f", x) + ", " + String.format("%.1f", y) + ")");

        for (Balloon b : balloons) {
            double dx = b.getX() - this.x;
            double dy = b.getY() - this.y;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist <= BLAST_RADIUS) {
                b.takeDamage(damage);
                System.out.println("   -> Dégâts de zone : Un ballon a été touché par l'explosion !");
            }
        }
    }


}
