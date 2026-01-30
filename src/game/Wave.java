package game;

/**
 * Represents a wave of balloons to be spawned.
 * A wave contains a specific number of each balloon type.
 */
public class Wave {

    private final int redBallonCount;
    private final int blueBallonCount;
    private final int greenBallonCount;

    /**
     * Create a wave with the specified number of each balloon type
     * @param redBallonCount number of level 1 balloons (hp = 1)
     * @param blueBallonCount number of level 2 balloons (hp = 2)
     * @param greenBallonCount number of level 4 balloons (hp = 4)
     */
    public Wave(int redBallonCount, int blueBallonCount, int greenBallonCount) {
        this.redBallonCount = redBallonCount;
        this.blueBallonCount = blueBallonCount;
        this.greenBallonCount = greenBallonCount;
    }

    /**
     * Get the number of red balloons in this wave
     * @return the count of red balloons
     */
    public int getRedBallonCount() {
        return redBallonCount;
    }

    /**
     * Get the number of blue balloons in this wave
     * @return the count of blue balloons
     */
    public int getBlueBallonCount() {
        return blueBallonCount;
    }

    /**
     * Get the number of green balloons in this wave
     * @return the count of green balloons
     */
    public int getGreenBallonCount() {
        return greenBallonCount;
    }

    /**
     * Get the total number of balloons in this wave
     * @return the total count of all balloon types
     */
    public int getTotalCount() {
        return redBallonCount + blueBallonCount + greenBallonCount;
    }
}
