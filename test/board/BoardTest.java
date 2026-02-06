package board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.CellType;
import util.Position;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    private BoardRandom board;
    private final int width = 6;
    private final int height = 10;

    @BeforeEach
    void setUp() {
        // Initialize a BoardMode1 instance before each test
        board = new BoardRandom(width, height);
    }

    // --- General Board Tests ---

    @Test
    void testIsPositionValidWithValidCoordinates() {
        // Test corners
        assertTrue(board.isPositionValid(new Position(0, 0)), "Top-left corner should be valid");
        assertTrue(board.isPositionValid(new Position(width - 1, height - 1)), "Bottom-right corner should be valid");

        // Test middle
        assertTrue(board.isPositionValid(new Position(5, 5)), "Middle position should be valid");
    }

    @Test
    void testIsPositionValidWithInvalidCoordinates() {
        // Test negatives
        assertFalse(board.isPositionValid(new Position(-1, 0)), "Negative X should be invalid");
        assertFalse(board.isPositionValid(new Position(0, -1)), "Negative Y should be invalid");

        // Test out of bounds
        assertFalse(board.isPositionValid(new Position(width, 0)), "X equal to width should be invalid");
        assertFalse(board.isPositionValid(new Position(0, height)), "Y equal to height should be invalid");
    }

    @Test
    void testGetCellWithValidPosition() {
        Position pos = new Position(2, 2);
        Cell cell = board.getCell(pos);

        assertNotNull(cell);
        assertEquals(pos, cell.getPos());
    }

    @Test
    void testGetCellWithInvalidPosition() {
        Position invalidPos = new Position(width + 1, height + 1);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            board.getCell(invalidPos);
        });
    }

    // --- BoardMode1 Tests ---

    @Test
    void testPathInitialization() {
        List<Position> path = board.getPath();
        assertNotNull(path);
        assertFalse(path.isEmpty());
    }

    @Test
    void testPathStartAndEndEdges() {
        List<Position> path = board.getPath();

        Position start = path.get(0);
        Position end = path.get(path.size()-1);

        assertEquals(0, start.getX());
        assertEquals(width - 1, end.getX());
    }

    @Test
    void testPathContinuity() {
        List<Position> path = board.getPath();

        for (int i = 0; i < path.size() - 1; i++) {
            Position current = path.get(i);
            Position next = path.get(i + 1);

            // Calculate Manhattan distance
            int dx = Math.abs(current.getX() - next.getX());
            int dy = Math.abs(current.getY() - next.getY());
            int distance = dx + dy;

            assertEquals(1, distance);
        }
    }

    @Test
    void testPathCellsAreCorrectType() {
        List<Position> path = board.getPath();

        for (Position pos : path) {
            Cell cell = board.getCell(pos);
            assertEquals(CellType.PATH, cell.getType());
        }
    }

    @Test
    void testNonPathCellsAreLand() {
        List<Position> path = board.getPath();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Position currentPos = new Position(x, y);

                if (!path.contains(currentPos)) {
                    Cell cell = board.getCell(currentPos);
                    assertEquals(CellType.LAND, cell.getType());
                }
            }
        }
    }
}