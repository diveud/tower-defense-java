package tower;

import balloon.Balloon;
import evolution.StatEvolution;
import projectile.Projectile;
import projectile.VerySharpDartProjectile;
import util.Position;
import java.util.List;

/** Le singe tireur d'élite (damage=4, range=infinie, cadence=20, cost=500) */
public class SniperMonkey extends Tower {

    public SniperMonkey(Position pos) {

        super(pos, -1, 20, 500, 4);
        this.availableEvolutions.add(new StatEvolution("Cadence +25%", 200, 1.0, 0.8, 0));
        this.availableEvolutions.add(new StatEvolution("Puissance +2", 300, 1.0, 1.0, 2));
    }

    @Override
    public Projectile action(Balloon target, int time) {
        //System.out.println("[t=" + (time * 100) + "ms] Sniper: tir vers" + target + "(PV restants: " + target.getHp() + ")");
        return new VerySharpDartProjectile(this.pos, target, this.damage);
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
//            System.out.println("[t=" + time + "] Sniper: ballon touché");
//            cooldown = cadence;
//        }
//    }
}
