package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;


public abstract class AOEProjectile extends Projectile {

    protected double blastRadius;
    protected String name;

    public AOEProjectile(Position startPos, Balloon target, int damage, double speed, double blastRadius, String name) {
        super(startPos, target, damage, speed);
        this.blastRadius = blastRadius;
        this.name = name;
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        System.out.println("-> BOUM ! " + name + " a explosé !");

        for (Balloon b : balloons) {
            double dx = b.getX() - this.x;
            double dy = b.getY() - this.y;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist <= blastRadius) {
                b.takeDamage(damage);
                System.out.println("   -> Dégâts de zone : Un ballon a été touché !");
            }
        }
    }
}