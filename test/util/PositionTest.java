package util;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class PositionTest {

    private Position p1;
    private Position p2;
    private Position p3;

    @Before
    public void before() {
        p1 = new Position(3, 4);
        p2 = new Position(3, 4);
        p3 = new Position(0, 0);
    }

    @Test
    public void positionIsCorrectAtCreationTest() {
        assertEquals(3, p1.getX());
        assertEquals(4, p1.getY());
    }

    @Test
    public void positionsAreEqualsTest(){
        assertTrue(p1.equals(p2));
        assertFalse(p1.equals(p3));
    }

    @Test
    public void positionDistanceTest(){
        assertEquals(5.0, p3.distance(p1), 0.1);
    }

    @Test
    public void positionNegativeDistanceTest(){
        Position p4 = new Position(-3, -4);
        assertEquals(5.0, p3.distance(p4), 0.1);
    }
}
