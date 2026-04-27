package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;


public abstract class AOEProjectile extends Projectile {

    protected double blastRadius;
    protected String name;

    /**
     * Constructs an AOEProjectile
     * @param startPos The starting position of the projectile
     * @param target The primarily targeted balloon
     * @param damage The amount of damage to deal to balloons within the blast radius
     * @param speed The flight speed of the projectile
     * @param blastRadius The radius around the impact point where balloons take damage
     * @param name The display name of the projectile
     */
    public AOEProjectile(Position startPos, Balloon target, int damage, double speed, double blastRadius, String name) {
        super(startPos, target, damage, speed);
        this.blastRadius = blastRadius;
        this.name = name;
    }

    /**
     * Triggers the explosion, dealing damage to all balloons within the blast radius
     * @param balloons The list of all balloons currently on the board
     */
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