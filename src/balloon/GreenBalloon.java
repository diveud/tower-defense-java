package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 3 Balloon ( hp = 4)
 */
public class GreenBalloon extends Balloon{

    private static final int HP = 4;

    public GreenBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public GreenBalloon(Position position,double speed,  Direction direction) {
        super(position, HP, speed, direction);
    }
}
