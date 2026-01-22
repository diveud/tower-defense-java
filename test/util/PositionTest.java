package util;

import static org.junit.Assert.*;
import org.junit.Test;

public class PositionTest {

    @Test
    public void positionIsCorrectAtcreationTest(){
        Position p = new Position(3,4);
        assertEquals(3, p.getX());
        assertEquals(4, p.getY());
    }
}
