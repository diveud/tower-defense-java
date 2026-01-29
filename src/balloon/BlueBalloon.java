package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 2 Balloon ( hp = 2)
 */
public class BlueBalloon extends Balloon{
    public BlueBalloon(Position position, double speed) {
        super(position, 2, speed);
    }

    public BlueBalloon(Position position, int speed, Direction direction) {
        super(position, 2, speed, direction);
    }
}
