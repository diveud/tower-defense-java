package tower;

import balloon.Balloon;
import util.Position;
import java.util.List;

/** La tourelle qui envoie des aiguilles (damage=1, range=80, cadence=12, cost=350) */
public class NeedleTurret extends Tower {

    public NeedleTurret(Position pos) {
        super(pos, 80, 12, 350, 1);
    }

    @Override
    public void tick(List<Balloon> balloons, int time) {
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        List<Balloon> inRange = getBalloonsInRange(balloons);
        Balloon target = getMostAdvanced(inRange);
        if (target != null) {
            target.takeDamage(damage);
            System.out.println("[t=" + time + "] Tourelle: ballon touché");
            cooldown = cadence;
        }
    }
}
