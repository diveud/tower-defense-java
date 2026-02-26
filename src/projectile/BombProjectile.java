package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class BombProjectile extends Projectile{

    private static final double BLAST_RADIUS = 1.5;

    public BombProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 1.5); // La bombe est un peu plus lente (1.5)
    }

    

}
