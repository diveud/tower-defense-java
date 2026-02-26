package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class VerySharpDartProjectile extends Projectile {

    public VerySharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 6.0);
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> Fléchette de sniper : impact fatal ! (" + damage + " dégâts)");
    }
}