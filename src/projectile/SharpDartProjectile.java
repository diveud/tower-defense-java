package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class SharpDartProjectile extends Projectile {

    public SharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 3.0);
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette pointue : impact sur le ballon ! (" + damage + " dégâts)");
    }
}
