package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 2 Balloon ( hp = 2)
 */
public class L2BlueBalloon extends Balloon{

    private static final int HP = 2;
    private static final int SPEED = 1;

    public L2BlueBalloon(Position position) {
        super(position, HP, SPEED);
    }
    public L2BlueBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public L2BlueBalloon(Position position, Direction direction) {
        super(position, HP, SPEED, direction);
    }

    public L2BlueBalloon(Position position,double speed, Direction direction) {
        super(position, HP, speed, direction);
    }
}
