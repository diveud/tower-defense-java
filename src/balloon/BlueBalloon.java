package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 2 Balloon ( hp = 2)
 */
public class BlueBalloon extends Balloon{

    private static final int HP = 2;
    private static final int SPEED = 1;

    public BlueBalloon(Position position) {
        super(position, HP, SPEED);
    }
    public BlueBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public BlueBalloon(Position position, Direction direction) {
        super(position, HP, SPEED, direction);
    }

    public BlueBalloon(Position position,double speed, Direction direction) {
        super(position, HP, speed, direction);
    }
}
