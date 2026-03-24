package tower;

import balloon.Balloon;
import evolution.StatEvolution;
import projectile.DartProjectile;
import projectile.Projectile;
import util.Position;
import java.util.List;

/** Le singe qui envoie des fléchettes (damage=1, range=100, cadence=10, cost=200) */
public class MonkeyTower extends Tower {

    public MonkeyTower(Position pos) {

        super(pos, 100, 10, 200, 1);
        this.availableEvolutions.add(new StatEvolution("Portée +25%", 100, 1.25, 1.0, 0));
        this.availableEvolutions.add(new StatEvolution("Cadence +25%", 150, 1.0, 0.8, 0));
        this.availableEvolutions.add(new StatEvolution("Puissance +1", 250, 1.0, 1.0, 1));
    }

    public Projectile action(Balloon target, int time) {
        //System.out.println("[t=" + (time * 100) + "ms] Singe:  tir vers" + target + "(PV restants: " + target.getHp() + ")");
        return new DartProjectile(this.pos, target, this.damage);
    }
//    @Override
//    public void tick(List<Balloon> balloons, int time) {
//        if (cooldown > 0) {
//            cooldown--;
//            return;
//        }
//        List<Balloon> inRange = getBalloonsInRange(balloons);
//        Balloon target = getMostAdvanced(inRange);
//        if (target != null) {
//            target.takeDamage(damage);
//            System.out.println("[t=" + time + "] Singe: ballon touché");
//            cooldown = cadence;
//        }
//    }
}
