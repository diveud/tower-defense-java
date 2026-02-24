package board;

import balloon.L2BlueBalloon;
import balloon.L1RedBalloon;
import balloon.L4GreenBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import util.Direction;
import util.Position;


public class BoardLinearTest {
    private BoardLinear board;
    private final int width = 10;
    private final int height = 10;

    @BeforeEach
    void setUp() {
        board = new BoardLinear(width, height,2);
    }
    @Test
    void testBoardCreation() {
        assertNotNull(board);
        assertEquals(width, board.getWidth());
        assertEquals(height, board.getHeight());
    }

    @Test
    void testAddBalloonWithDirection() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(0, 5), Direction.RIGHT);
        board.addBalloon(b);
        assertEquals(1, board.getBalloons().size());
    }

    @Test
    void testTickMovesBalloonRight() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(0, 5), Direction.RIGHT);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getX() > 0, "Le ballon devrait se deplacer vers la droite");
    }

    @Test
    void testTickMovesBalloonLeft() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(9, 5), Direction.LEFT);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getX() < 9, "Le ballon devrait se deplacer vers la gauche");
    }

    @Test
    void testTickMovesBalloonDown() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 0), Direction.DOWN);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getY() > 0, "Le ballon devrait se deplacer vers le bas");
    }

    @Test
    void testTickMovesBalloonUp() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 9), Direction.UP);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getY() < 9, "Le ballon devrait se deplacer vers le haut");
    }

    @Test
    void testBalloonEscapesRight() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(9, 5), Direction.RIGHT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesLeft() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(0, 5), Direction.LEFT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesDown() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 9), Direction.DOWN);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesUp() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 0), Direction.UP);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonDoesNotEscapeImmediatelyFromMiddle() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 5), Direction.RIGHT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(0, escaped);
        assertTrue(board.hasBalloonsRemaining());
    }

    @Test
    void testFrozenBalloonDoesNotMove() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 5), Direction.RIGHT);
        b.freeze(3);
        board.addBalloon(b);

        double xBefore = b.getX();
        board.tick();
        assertEquals(xBefore, b.getX(), "Le ballon gele ne devrait pas bouger");
    }

    @Test
    void testFrozenBalloonMovesAfterThaw() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(5, 5), Direction.RIGHT);
        b.freeze(1);
        board.addBalloon(b);

        double xBefore = b.getX();
        board.tick(); // gele, ne bouge pas, timer decremente a 0
        assertEquals(xBefore, b.getX());

        board.tick(); // plus gele, bouge
        assertTrue(b.getX() > xBefore, "Le ballon devrait bouger apres le degel");
    }

    @Test
    void testMultipleBalloonsMultipleDirections() {
        L2BlueBalloon b1 = new L2BlueBalloon(new Position(0, 5), Direction.RIGHT);
        L1RedBalloon b2 = new L1RedBalloon(new Position(5, 0), Direction.DOWN);
        L4GreenBalloon b3 = new L4GreenBalloon(new Position(9, 5), Direction.LEFT);

        board.addBalloon(b1);
        board.addBalloon(b2);
        board.addBalloon(b3);

        assertEquals(3, board.getBalloons().size());

        board.tick();

        // Tous les ballons se deplacent dans leur direction
        assertTrue(b1.getX() > 0);
        assertTrue(b2.getY() > 0);
        assertTrue(b3.getX() < 9);
    }

    @Test
    void testBalloonTraversesBoard() {
        L2BlueBalloon b = new L2BlueBalloon(new Position(0, 5), Direction.RIGHT);
        board.addBalloon(b);

        int totalEscaped = 0;
        for (int i = 0; i < width * 2 && board.hasBalloonsRemaining(); i++) {
            totalEscaped += board.tick();
        }

        assertEquals(1, totalEscaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testAllCellsBuildableInMode2() {
        //En mode 2, toutes les cases sont LAND (pas de chemin predefini)
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Position pos = new Position(x, y);
                assertTrue(board.getCell(pos).isBuildable(),"Toutes es cases doivent etre constructibles en mode 2");
            }
        }
    }
}
