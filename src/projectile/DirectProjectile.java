package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;


public abstract class DirectProjectile extends Projectile {

    protected String name;

    public DirectProjectile(Position startPos, Balloon target, int damage, double speed, String name) {
        super(startPos, target, damage, speed);
        this.name = name;
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> " + name + " : impact sur le ballon ! (" + damage + " dégâts)");
    }
}