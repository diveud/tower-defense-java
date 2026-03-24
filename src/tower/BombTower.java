package tower;

import balloon.Balloon;
import evolution.ProjectileEvolution;
import evolution.StatEvolution;
import projectile.BombProjectile;
import projectile.ExtraBombProjectile;
import projectile.Projectile;
import util.Position;
import java.util.List;

/** La tour qui envoie des bombes — effet à distance (damage=2, range=150, cadence=18, cost=600) */
public class BombTower extends Tower {

    /** Blast radius around the primary target */
    private static final double BLAST_RADIUS = 1.5;

    private boolean hasExtraBomb = false;

    public BombTower(Position pos) {

        super(pos, 150, 18, 600, 2);
        this.availableEvolutions.add(new StatEvolution("Puissance +1", 200, 1.0, 1.0, 1));
        this.availableEvolutions.add(new StatEvolution("Portée +50%", 250, 1.5, 1.0, 0));
        this.availableEvolutions.add(new StatEvolution("Cadence +25%", 300, 1.0, 0.8, 0));
        this.availableEvolutions.add(new ProjectileEvolution("Extra bombe", 400));
    }

    @Override
    public Projectile action(Balloon target, int time) {
        //System.out.println("[t=" + (time * 100) + "ms] Canon: tir bombe vers " + target);
        if (hasExtraBomb) {
            return new ExtraBombProjectile(this.pos, target, this.damage);
        }
        return new BombProjectile(this.pos, target, this.damage);
    }

    public void setHasExtraBomb(boolean b) {
        this.hasExtraBomb = b;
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
//            // Area-of-effect: hit all balloons within BLAST_RADIUS of the target
//            for (Balloon b : balloons) {
//                double dx = b.getX() - target.getX();
//                double dy = b.getY() - target.getY();
//                double dist = Math.sqrt(dx * dx + dy * dy);
//                if (dist <= BLAST_RADIUS) {
//                    b.takeDamage(damage);
//                    System.out.println("[t=" + time + "] Bombe: ballon touché");
//                }
//            }
//            cooldown = cadence;
//        }
//    }
}
