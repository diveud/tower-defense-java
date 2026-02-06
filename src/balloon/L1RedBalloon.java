package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 1 Balloon ( hp = 1)
 */
public class L1RedBalloon extends Balloon{

    private static final int HP = 1;
    private static final int SPEED = 1;
    public L1RedBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public L1RedBalloon(Position position,double speed ,Direction direction) {
        super(position, HP, speed, direction);
    }

    public L1RedBalloon(Position position) {
        super(position, HP, SPEED);
    }

    public L1RedBalloon(Position position ,Direction direction) {
        super(position, HP, SPEED, direction);
    }
}
