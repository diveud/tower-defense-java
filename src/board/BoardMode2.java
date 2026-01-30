package board;

import java.util.Iterator;

import balloon.Balloon;

public class BoardMode2  extends Board {
    public BoardMode2(int width, int height) {
        super(width, height);
    }


    /**
     * Advance the game by one tick for Mode 2.
     * Each non-frozen balloon moves in its own direction.
     * @return the number of balloons that escaped
     */
    @Override
    public int tick() {
        for (Balloon balloon : getBalloons()) {
            if (!balloon.isFrozen()) {
                balloon.move();
            }
        }

        updateBalloonTimers();

        return removeFinishedBalloons();
    }

    /**
     * Remove balloons that have exited the board
     * @return the number of balloons removed
     */
    @Override
    protected int removeFinishedBalloons() {
        int escaped = 0;
        Iterator<Balloon> iterator = getBalloons().iterator();
        while (iterator.hasNext()) {
            Balloon balloon = iterator.next();
            if (balloon.hasExitedBoard(width, height)) {
                iterator.remove();
                escaped++;
            }
        }
        return escaped;
    }

}