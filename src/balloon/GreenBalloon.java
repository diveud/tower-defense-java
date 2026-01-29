package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 3 Balloon ( hp = 4)
 */
public class GreenBalloon extends Balloon{
    public GreenBalloon(Position position, int speed, Direction direction) {
        super(position,4, speed, direction);
    }

    public GreenBalloon(Position position, double speed) {
        super(position,4, speed);
    }
}
