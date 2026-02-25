package tower;

import balloon.Balloon;
import util.Position;
import java.util.List;

/** La tour qui glace les ballons (range=100, cadence=15, cost=400) */
public class IceTower extends Tower {

    private static final int FREEZE_DURATION = 5;

    public IceTower(Position pos) {
        super(pos, 100, 15, 400, 0);
    }

    @Override
    public void tick(List<Balloon> balloons, int time) {
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        List<Balloon> inRange = getBalloonsInRange(balloons);
        if (!inRange.isEmpty()) {
            for (Balloon b : inRange) {
                if (!b.isFrozen()) {
                    b.freeze(FREEZE_DURATION);
                    System.out.println("[t=" + time + "] Glace: ballon arrêté");
                }
            }
            cooldown = cadence;
        }
    }
}
