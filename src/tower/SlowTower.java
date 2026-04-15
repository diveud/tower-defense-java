package tower;

import balloon.Balloon;
import projectile.Projectile;
import util.Position;

/** La tour qui ralentit les ballons (range=100, cadence=15, cost=500) */
public class SlowTower extends Tower {

    private static final int SLOW_DURATION = 10;
    private static final double SLOW_FACTOR = 0.5;

    public SlowTower(Position pos) {
        super(pos, 100, 15, 500, 0);
    }

    @Override
    public Projectile action(Balloon target, int time) {
        if (!target.isSlowed()) {
            target.slow(SLOW_DURATION,SLOW_FACTOR);
            return null;
        }
        return null;
    }
}
