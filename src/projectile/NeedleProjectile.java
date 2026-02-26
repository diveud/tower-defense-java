package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class NeedleProjectile extends Projectile {

    public NeedleProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 2.5);
    }
}
