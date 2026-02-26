package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class NeedleProjectile extends Projectile {

    public NeedleProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 2.5);
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Aiguille : impact sur le ballon ! (" + damage + " dégâts)");
    }
}
