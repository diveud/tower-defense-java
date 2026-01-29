package balloon;

import util.Direction;
import util.Position;

import java.util.List;

public abstract class Balloon {
    /** Position x */
    protected double x;

    /** Position y */
    protected double y;

    /** Initial speed of this Balloon*/
    protected double baseSpeed;

    /** Current hp of this Balloon*/
    protected int hp;

    /** Next index of this Balloon's path*/
    protected int pathIndex;

    /** An int freeze timer if ever this Balloon get frozen*/
    protected int freezeTimer;

    /** An int slow timer if ever this Balloon get slowed*/
    protected int slowTimer;

    /** A slow Coefficient*/
    protected double slowFactor;

    /** This balloon direction, null for Mode1*/
    protected Direction direction;
}
