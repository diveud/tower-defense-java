package tower;

import balloon.Balloon;
import projectile.Projectile;
import util.Position;
import java.util.List;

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
            System.out.println("[t=" + (time * 100) + "ms] Glu: ballon : " + target + " ralenti");
            return null;
        }
        return null;
    }
//    @Override
//    public void tick(List<Balloon> balloons, int time) {
//        if (cooldown > 0) {
//            cooldown--;
//            return;
//        }
//        List<Balloon> inRange = getBalloonsInRange(balloons);
//        if (!inRange.isEmpty()) {
//            for (Balloon b : inRange) {
//                if (!b.isSlowed()) {
//                    b.slow(SLOW_DURATION, SLOW_FACTOR);
//                    System.out.println("[t=" + time + "] Ralenti: ballon ralenti");
//                }
//            }
//            cooldown = cadence;
//        }
//    }
}
