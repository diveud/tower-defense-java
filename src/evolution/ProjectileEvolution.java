package evolution;

import tower.Tower;
import tower.BombTower;

/**
 * Represents an evolution that changes the type of projectile fired by a Tower.
 * Specifically designed to upgrade a BombTower to fire Extra Bombs.
 */
public class ProjectileEvolution extends Evolution {

    /**
     * Create a ProjectileEvolution with the given name and cost.
     *
     * @param name the name of the evolution (e.g., "Extra bombe")
     * @param cost the purchase cost of the evolution
     */
    public ProjectileEvolution(String name, int cost) {
        super(name, cost);
    }

    /**
     * Apply this evolution to the specified tower.
     * If the tower is a BombTower, it activates the Extra Bomb projectile mode.
     *
     * @param tower the tower to upgrade
     */
    public void apply(Tower tower) {
        if (tower instanceof BombTower) {
            BombTower bombTower = (BombTower) tower;
            bombTower.setHasExtraBomb(true);
        }
    }

    /**
     * Revert this evolution on the specified tower.
     * If the tower is a BombTower, it deactivates the Extra Bomb mode,
     * returning it to standard bomb projectiles.
     *
     * @param tower the tower to downgrade
     */
    public void revert(Tower tower) {
        if (tower instanceof BombTower) {
            BombTower bombTower = (BombTower) tower;
            bombTower.setHasExtraBomb(false);
        }
    }
}