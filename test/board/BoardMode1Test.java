package board;

import balloon.BlueBalloon;
import balloon.RedBalloon;
import balloon.GreenBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardMode1Test {

    private BoardMode1 board;

    @BeforeEach
    void setUp() {
        board = new BoardMode1(10, 10);
    }

    @Test
    void testHasBalloonsRemainingEmpty() {
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testHasBalloonsRemainingWithBalloons() {
        Position start = board.getPath().get(0);
        board.addBalloon(new BlueBalloon(start));
        assertTrue(board.hasBalloonsRemaining());
    }

    @Test
    void testTickMovesBalloons() {
        Position start = board.getPath().get(0);
        BlueBalloon balloon = new BlueBalloon(start);
        board.addBalloon(balloon);

        double xBefore = balloon.getX();
        double yBefore = balloon.getY();

        board.tick();

        // Le ballon doit avoir bouger
        boolean moved = balloon.getX() != xBefore || balloon.getY() != yBefore;
        assertTrue(moved, "Le ballon aurait du se deplacer apres un tick");
    }
    @Test
    void testTickDoesNotMoveFrozenBalloon() {
        Position start = board.getPath().get(0);
        BlueBalloon balloon = new BlueBalloon(start);
        balloon.freeze(5);
        board.addBalloon(balloon);

        double xBefore = balloon.getX();
        double yBefore = balloon.getY();

        board.tick();

        // Le Ballon ne bouge pas
        assertEquals(xBefore, balloon.getX());
        assertEquals(yBefore, balloon.getY());
    }

    @Test
    void testTickDecrementsFreezeTimer() {
        Position start = board.getPath().get(0);
        BlueBalloon balloon = new BlueBalloon(start);
        balloon.freeze(3);
        board.addBalloon(balloon);

        board.tick();
        assertEquals(2, balloon.getFreezeTimer());

        board.tick();
        assertEquals(1, balloon.getFreezeTimer());

        board.tick();
        assertEquals(0, balloon.getFreezeTimer());
        assertFalse(balloon.isFrozen());
    }
}