package balloon;

import util.Direction;
import util.Position;
/**
 * A Classe for Level 3 Balloon ( hp = 4)
 */
public class GreenBalloon extends Balloon{

    private static final int HP = 4;
    private static final int SPEED = 1;

    public GreenBalloon(Position position, double speed) {
        super(position, HP, speed);
    }

    public GreenBalloon(Position position,double speed,  Direction direction) {
        super(position, HP, speed, direction);
    }

    public GreenBalloon(Position position) {
        super(position, HP, SPEED);
    }

    public GreenBalloon(Position position,  Direction direction) {
        super(position, HP, SPEED, direction);
    }
}
