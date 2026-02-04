package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 2 Balloon ( hp = 2)
 */
public class BlueBalloon extends Balloon{

    private static final int HP = 2;

    public BlueBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public BlueBalloon(Position position,double speed, Direction direction) {
        super(position, HP, speed, direction);
    }
}
