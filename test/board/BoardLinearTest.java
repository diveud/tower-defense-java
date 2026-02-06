package board;

import balloon.BlueBalloon;
import balloon.RedBalloon;
import balloon.GreenBalloon;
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
        board = new BoardLinear(width, height);
    }
    @Test
    void testBoardCreation() {
        assertNotNull(board);
        assertEquals(width, board.getWidth());
        assertEquals(height, board.getHeight());
    }

    @Test
    void testAddBalloonWithDirection() {
        BlueBalloon b = new BlueBalloon(new Position(0, 5), Direction.RIGHT);
        board.addBalloon(b);
        assertEquals(1, board.getBalloons().size());
    }

    @Test
    void testTickMovesBalloonRight() {
        BlueBalloon b = new BlueBalloon(new Position(0, 5), Direction.RIGHT);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getX() > 0, "Le ballon devrait se deplacer vers la droite");
    }

    @Test
    void testTickMovesBalloonLeft() {
        BlueBalloon b = new BlueBalloon(new Position(9, 5), Direction.LEFT);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getX() < 9, "Le ballon devrait se deplacer vers la gauche");
    }

    @Test
    void testTickMovesBalloonDown() {
        BlueBalloon b = new BlueBalloon(new Position(5, 0), Direction.DOWN);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getY() > 0, "Le ballon devrait se deplacer vers le bas");
    }

    @Test
    void testTickMovesBalloonUp() {
        BlueBalloon b = new BlueBalloon(new Position(5, 9), Direction.UP);
        board.addBalloon(b);

        board.tick();
        assertTrue(b.getY() < 9, "Le ballon devrait se deplacer vers le haut");
    }

    @Test
    void testBalloonEscapesRight() {
        BlueBalloon b = new BlueBalloon(new Position(9, 5), Direction.RIGHT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesLeft() {
        BlueBalloon b = new BlueBalloon(new Position(0, 5), Direction.LEFT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesDown() {
        BlueBalloon b = new BlueBalloon(new Position(5, 9), Direction.DOWN);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonEscapesUp() {
        BlueBalloon b = new BlueBalloon(new Position(5, 0), Direction.UP);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(1, escaped);
        assertFalse(board.hasBalloonsRemaining());
    }

    @Test
    void testBalloonDoesNotEscapeImmediatelyFromMiddle() {
        BlueBalloon b = new BlueBalloon(new Position(5, 5), Direction.RIGHT);
        board.addBalloon(b);

        int escaped = board.tick();
        assertEquals(0, escaped);
        assertTrue(board.hasBalloonsRemaining());
    }

    @Test
    void testFrozenBalloonDoesNotMove() {
        BlueBalloon b = new BlueBalloon(new Position(5, 5), Direction.RIGHT);
        b.freeze(3);
        board.addBalloon(b);

        double xBefore = b.getX();
        board.tick();
        assertEquals(xBefore, b.getX(), "Le ballon gele ne devrait pas bouger");
    }

    @Test
    void testFrozenBalloonMovesAfterThaw() {
        BlueBalloon b = new BlueBalloon(new Position(5, 5), Direction.RIGHT);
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
        BlueBalloon b1 = new BlueBalloon(new Position(0, 5), Direction.RIGHT);
        RedBalloon b2 = new RedBalloon(new Position(5, 0), Direction.DOWN);
        GreenBalloon b3 = new GreenBalloon(new Position(9, 5), Direction.LEFT);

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
        BlueBalloon b = new BlueBalloon(new Position(0, 5), Direction.RIGHT);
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
