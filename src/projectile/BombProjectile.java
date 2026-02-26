package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class BombProjectile extends Projectile{

    private static final double BLAST_RADIUS = 1.5;

    public BombProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 1.5);
    }

    @Override
    protected void hit(List<Balloon> balloons) {
        System.out.println("-> BOUM ! Explosion à la position (" + String.format("%.1f", x) + ", " + String.format("%.1f", y) + ")");

        for (Balloon b : balloons) {
            double dx = b.getX() - this.x;
            double dy = b.getY() - this.y;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist <= BLAST_RADIUS) {
                b.takeDamage(damage);
                System.out.println("   -> Dégâts de zone : Un ballon a été touché par l'explosion !");
            }
        }
    }


}
