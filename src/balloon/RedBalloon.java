package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 1 Balloon ( hp = 1)
 */
public class RedBalloon extends Balloon{
    public RedBalloon(Position position, double speed) {
        super(position, 1, speed);
    }

    public RedBalloon(Position position, int speed, Direction direction) {
        super(position, 1, speed, direction);
    }
}
