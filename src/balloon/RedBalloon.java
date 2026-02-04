package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 1 Balloon ( hp = 1)
 */
public class RedBalloon extends Balloon{

    private static final int HP = 1;

    public RedBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public RedBalloon(Position position,double speed ,Direction direction) {
        super(position, HP, speed, direction);
    }
}
