package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class VerySharpDartProjectile extends Projectile {

    public VerySharpDartProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 6.0);
    }
}