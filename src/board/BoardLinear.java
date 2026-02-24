package board;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import util.Direction;
import util.Position;


import balloon.Balloon;

public class BoardLinear  extends Board {

    // path start
    private List<Position> pathStarts;
    // path direction
    private List<Direction> pathDirections;

    public BoardLinear(int width, int height, int nbChemin) {
        super(width, height);
        this.pathStarts = new ArrayList<>();
        this.pathDirections = new ArrayList<>();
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

    @Override
    public Position getStartPos() {
        return null; 
    }

    @Override
    public Position getEndPos() {
        return null;
    }

    @Override
    protected boolean areConnectedInPath(int x1, int y1, int x2, int y2) {
        return getCell(new util.Position(x1, y1)).getType() == util.CellType.PATH && 
               getCell(new util.Position(x2, y2)).getType() == util.CellType.PATH;
    }
}