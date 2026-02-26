package projectile;

import balloon.Balloon;
import util.Position;
import java.util.List;

public class DartProjectile extends Projectile {

    public DartProjectile(Position startPos, Balloon target, int damage){

        super(startPos,target,damage,2.0);
    }


}
