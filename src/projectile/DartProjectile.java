package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class DartProjectile extends Projectile {

    public DartProjectile(Position startPos, Balloon target, int damage){

        super(startPos,target,damage,2.0);
    }
    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette : impact sur le ballon ! (" + damage + " dégâts)");
    }

}
