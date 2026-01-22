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
    }
}
