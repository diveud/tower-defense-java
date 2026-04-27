package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;


public abstract class DirectProjectile extends Projectile {

    protected String name;

    /**
     * Constructs a DirectProjectile
     * @param startPos The starting position of the projectile
     * @param target The targeted balloon
     * @param damage The amount of damage to deal upon impact
     * @param speed The flight speed of the projectile
     * @param name The display name of the projectile
     */
    public DirectProjectile(Position startPos, Balloon target, int damage, double speed, String name) {
        super(startPos, target, damage, speed);
        this.name = name;
    }


    /**
     * Applies damage directly to the target balloon upon impact
     * @param balloons The list of all balloons on the board 
     */
    protected void hit(List<Balloon> balloons) {
        target.takeDamage(this.damage);
        System.out.println("   -> " + name + " : impact sur le ballon ! (" + damage + " dégâts)");
    }
}