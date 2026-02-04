package board;

import util.*;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CellTest {

    private Cell landCell;
    private Cell pathCell;
    private Position pos1;
    private Position pos2;

    @Before
    public void setUp() {
        pos1 = new Position(2, 3);
        pos2 = new Position(5, 7);
        landCell = new Cell(pos1, CellType.LAND);
        pathCell = new Cell(pos2, CellType.PATH);
    }

//    @Test
//    public void cellIsCorrectAtCreationTest() {
//        assertEquals(pos1, landCell.getPos());
//        assertEquals(CellType.LAND, landCell.getType());
//        assertEquals(0, landCell.getTowers().size());
//    }

    @Test
    public void getPosReturnsCorrectPositionTest() {
        assertEquals(pos1, landCell.getPos());
        assertEquals(pos2, pathCell.getPos());
    }

    @Test
    public void getTypeReturnsCorrectTypeTest() {
        assertEquals(CellType.LAND, landCell.getType());
        assertEquals(CellType.PATH, pathCell.getType());
    }
//
//    @Test
//    public void addTowerTest() {
//        Tower tower = new Tower();
//
//        assertEquals(0, landCell.getTowers().size());
//        landCell.addTower(tower);
//        assertEquals(1, landCell.getTowers().size());
//    }
//
//    @Test
//    public void removeTowerTest() {
//        Tower tower = new Tower();
//        assertEquals(0, landCell.getTowers().size());
//        landCell.addTower(tower);
//        assertEquals(1, landCell.getTowers().size());
//        landCell.removeTower(tower);
//
//        assertEquals(0, landCell.getTowers().size());
//    }
//
//    @Test
//    public void addBalloonTest() {
//        Balloon balloon = new Balloon();
//        assertEquals(0, pathCell.getBalloons().size());
//        pathCell.addBalloon(balloon);
//
//        assertEquals(1, pathCell.getBalloons().size());
//    }
//
//    @Test
//    public void removeBalloonTest() {
//        Balloon balloon = new Balloon();
//        assertEquals(0, pathCell.getBalloons().size());
//        pathCell.addBalloon(balloon);
//        assertEquals(1, pathCell.getBalloons().size());
//        pathCell.removeBallon(balloon);
//
//        assertEquals(0, pathCell.getBalloons().size());
//    }

    @Test
    public void isBuildableReturnsTrueTest() {
        assertTrue(landCell.isBuildable());
    }

    @Test
    public void isBuildableReturnsFalseTest() {
        assertFalse(pathCell.isBuildable());
    }

    @Test
    public void cellEqualsReturnsFalseTest() {
        Cell c = new Cell(pos2, CellType.LAND);
        assertNotEquals(landCell, pathCell);
        assertNotEquals(landCell, c);
    }

    @Test
    public void cellEqualsReturnsTrueTest() {
        Cell c = new Cell(pos1, CellType.LAND);
        assertEquals(landCell, c);
    }

}
