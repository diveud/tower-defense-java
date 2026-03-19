package tower;

import balloon.Balloon;
import projectile.Projectile;
import util.Position;
import java.util.List;

/** La tour qui glace les ballons (range=100, cadence=15, cost=400) */
public class IceTower extends Tower {

    private static final int FREEZE_DURATION = 5;

    public IceTower(Position pos) {
        super(pos, 100, 15, 400, 0);
    }

    @Override
    public Projectile action(Balloon target, int time) {
        if (!target.isFrozen()) {
            target.freeze(FREEZE_DURATION);
            System.out.println("[t=" + (time * 100) + "ms] Glace: ballon : " + target +" gelé");
            return null;
        }
        return null;
    }
}
