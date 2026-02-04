package board;

import balloon.BlueBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;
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
}