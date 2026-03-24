package tower;

import balloon.Balloon;
import evolution.StatEvolution;
import projectile.Projectile;
import projectile.SharpDartProjectile;
import util.Position;
import java.util.List;

/** Le gorille — fléchettes pointues, très haute cadence (damage=2, range=200, cadence=3, cost=1200) */
public class Gorilla extends Tower {

    public Gorilla(Position pos) {

        super(pos, 200, 3, 1200, 2);


        this.availableEvolutions.add(new StatEvolution("Portée +50%", 400, 1.5, 1.0, 0));
        this.availableEvolutions.add(new StatEvolution("Puissance +2", 600, 1.0, 1.0, 2));
        this.availableEvolutions.add(new StatEvolution("Cadence +200%", 1000, 1.0, 1.0 / 3.0, 0));
    }

    @Override
    public Projectile action(Balloon target, int time) {
        //System.out.println("[t=" + (time * 100) + "ms] Gorille: tir vers" + target + "(PV restants: " + target.getHp() + ")");
        return new SharpDartProjectile(this.pos, target, this.damage);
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
//            System.out.println("[t=" + time + "] Gorille: ballon touché");
//            cooldown = cadence;
//        }
//    }
}
