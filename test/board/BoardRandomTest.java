package board;

import balloon.L2BlueBalloon;
import balloon.L1RedBalloon;
import balloon.L4GreenBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardRandomTest {

    private BoardRandom board;

    @BeforeEach
    void setUp() {
        board = new BoardRandom(10, 10);
    }

    @Test
    void testHasBalloonsRemainingEmpty() {
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testHasBalloonsRemainingWithBalloons() {
        Position start = board.getPath().get(0);
        board.addBalloon(new L2BlueBalloon(start,1.0));
        assertTrue(board.hasBalloonsRemaining());
    }

    @Test
    void testTickMovesBalloons() {
        Position start = board.getPath().get(0);
        L2BlueBalloon balloon = new L2BlueBalloon(start,1.0);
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
        L2BlueBalloon balloon = new L2BlueBalloon(start, 1.0);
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
        L2BlueBalloon balloon = new L2BlueBalloon(start, 1.0);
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
    @Test
    void testBalloonEscapesAtEndOfPath() {
        List<Position> path = board.getPath();
        // Placer le ballon a l'avant derniere position du chemin
        Position nearEnd = path.get(path.size() - 2);
        L2BlueBalloon balloon = new L2BlueBalloon(nearEnd, 1.0);
        // On force le pathIndex pour qu'il soit presque a la fin
        // On fait avancer le ballon le long du chemin jusqu'a l'avant-dernier point
        board.addBalloon(balloon);

        // Faire assez de ticks pour que le ballon atteigne la fin
        int maxTicks = path.size() * 2;
        int escaped = 0;
        for (int i = 0; i < maxTicks && board.hasBalloonsRemaining(); i++) {
            escaped += board.tick();
        }

        assertFalse(board.hasBalloonsRemaining());
        assertTrue(escaped > 0, "Au moins un ballon devrait s'etre echappe");
    }

    @Test
    void testTickReturnsZeroWhenNoBalloonEscapes() {
        Position start = board.getPath().get(0);
        int escaped = board.tick();
        assertEquals(0,escaped);
    }

    @Test
    void testMultipleBalloonsTick() {
        Position start = board.getPath().get(0);
        L2BlueBalloon b1 = new L2BlueBalloon(start);
        L1RedBalloon b2 = new L1RedBalloon(start);
        L4GreenBalloon b4 = new L4GreenBalloon(start);

        board.addBalloon(b1);
        board.addBalloon(b2);
        board.addBalloon(b4);

        assertEquals(3, board.getBalloons().size());

        board.tick();
        board.tick();
        board.tick();
        board.tick();

        // Tous les ballons doivent encore etre presents (pas encore arrives a la fin)
        assertEquals(3, board.getBalloons().size());
    }

    @Test
    void testRemoveBalloon() {
        Position start = board.getPath().get(0);
        L2BlueBalloon b = new L2BlueBalloon(start);
        board.addBalloon(b);
        assertEquals(1, board.getBalloons().size());

        board.removeBalloon(b);
        assertEquals(0, board.getBalloons().size());
    }
}