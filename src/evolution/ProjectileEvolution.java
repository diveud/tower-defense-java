package evolution;

import tower.Tower;
import tower.BombTower;

public class ProjectileEvolution extends Evolution {

    public ProjectileEvolution(String name, int cost) {
        super(name, cost);
    }

    public void apply(Tower tower) {
        if (tower instanceof BombTower) {
            BombTower bombTower = (BombTower) tower;
            bombTower.setHasExtraBomb(true);
        }
    }

    public void revert(Tower tower) {
        if (tower instanceof BombTower) {
            BombTower bombTower = (BombTower) tower;
            bombTower.setHasExtraBomb(false);
        }
    }
}