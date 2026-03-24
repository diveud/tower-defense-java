package projectile;

import balloon.Balloon;
import util.Position;

public class ExtraBombProjectile extends AOEProjectile {

    public ExtraBombProjectile(Position startPos, Balloon target, int damage) {
        super(startPos, target, damage, 2.0, 3.0, "Extra Bombe");
    }
}