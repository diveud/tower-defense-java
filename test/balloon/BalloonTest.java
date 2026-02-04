package balloon;

import util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BalloonTest {

    // Classe pour tester la classe abstraite Balloon
    private static class TestBalloon extends Balloon {
        public TestBalloon(Position position, int hp, double speed) {
            super(position, hp, speed);
        }

        public TestBalloon(Position position, int hp, int speed, Direction direction) {
            super(position, hp, speed, direction);
        }
    }

    private Balloon balloonMode1;
    private Balloon balloonMode2;
    private Position startPos;
    private List<Position> path;

    @BeforeEach
    public void before() {
        startPos = new Position(0, 0);
        balloonMode1 = new TestBalloon(startPos, 5, 1);
        balloonMode2 = new TestBalloon(startPos, 5, 2, Direction.RIGHT);
        
        path = new ArrayList<>();
        path.add(new Position(0, 0));
        path.add(new Position(1, 0));
        path.add(new Position(1, 1));
        path.add(new Position(2, 1));
    }

    @Test
    public void balloonIsCorrectAtCreationMode1Test() {
        assertEquals(0.0, balloonMode1.getX());
        assertEquals(0.0, balloonMode1.getY());
        assertEquals(5, balloonMode1.getHp());
        assertEquals(1.0, balloonMode1.getBaseSpeed());
        assertEquals(0, balloonMode1.getPathIndex());
        assertNull(balloonMode1.getDirection());
        assertEquals(0, balloonMode1.getFreezeTimer());
        assertEquals(0, balloonMode1.getSlowTimer());
    }

    @Test
    public void balloonIsCorrectAtCreationMode2Test() {
        assertEquals(0.0, balloonMode2.getX());
        assertEquals(0.0, balloonMode2.getY());
        assertEquals(5, balloonMode2.getHp());
        assertEquals(2.0, balloonMode2.getBaseSpeed());
        assertEquals(0, balloonMode2.getPathIndex());
        assertEquals(Direction.RIGHT, balloonMode2.getDirection());
    }




    // Test des methodes move
    @Test
    public void moveThrowsExceptionMode2Test() {
        assertThrows(WrongModeException.class, () -> balloonMode2.move(path));
    }

    @Test
    public void moveThrowsExceptionMode1Test() {
        assertThrows(WrongModeException.class, () -> balloonMode1.move());
    }

    @Test
    public void moveMode1ChangePositionTest() throws WrongModeException {
        assertEquals(0,0, balloonMode1.getX());
        balloonMode1.move(path);
        assertEquals(1,0, balloonMode1.getX());
    }

    @Test
    public void moveMode2ChangePositionTest() throws WrongModeException {
        assertEquals(0, balloonMode2.getX());
        balloonMode2.move();
        assertEquals(2, balloonMode2.getX());
    }

    @Test
    public void hasFinishedPathReturnsTrueTest() throws WrongModeException {
        balloonMode1.move(path);
        balloonMode1.move(path);
        balloonMode1.move(path);
        assertTrue(balloonMode1.hasFinishedPath(4));
    }

    @Test
    public void hasFinishedPathReturnsFalseTest() throws WrongModeException {
        assertFalse(balloonMode1.hasFinishedPath(4));
    }

    @Test
    public void hasFinishedPathThrowsExceptionTest() {
        assertThrows(WrongModeException.class, () -> balloonMode2.hasFinishedPath(4));
    }



    //Test de sortie ballon
    @Test
    public void hasExitedBoardRightReturnsTrueTest() throws WrongModeException {
        Balloon balloon = new TestBalloon(new Position(100, 0), 1, 1, Direction.RIGHT);
        assertTrue(balloon.hasExitedBoard(100, 100));
    }

    @Test
    public void hasExitedBoardLeftReturnsTrueTest() throws WrongModeException {
        Balloon balloon = new TestBalloon(new Position(-1, 0), 1, 1, Direction.LEFT);
        assertTrue(balloon.hasExitedBoard(100, 100));
    }

    @Test
    public void hasExitedBoardDownReturnsTrueTest() throws WrongModeException {
        Balloon balloon = new TestBalloon(new Position(0, 100), 1, 1, Direction.DOWN);
        assertTrue(balloon.hasExitedBoard(100, 100));
    }

    @Test
    public void hasExitedBoardUpReturnsTrueTest() throws WrongModeException {
        Balloon balloon = new TestBalloon(new Position(0, -1), 1, 1, Direction.UP);
        assertTrue(balloon.hasExitedBoard(100, 100));
    }

    @Test
    public void hasExitedBoardReturnsFalseTest() throws WrongModeException {
        Balloon balloon = new TestBalloon(new Position(5, 5), 1, 1, Direction.RIGHT);
        assertFalse(balloon.hasExitedBoard(10, 10));
    }

    @Test
    public void hasExitedBoardThrowsExceptionTest() {
        assertThrows(WrongModeException.class, () -> balloonMode1.hasExitedBoard(100, 100));
    }


    //Freeze test
    @Test
    public void freezeSetTimerTest() {
        balloonMode1.freeze(10);
        assertEquals(10, balloonMode1.getFreezeTimer());
    }

    @Test
    public void isFrozenReturnsTrueTest() {
        balloonMode1.freeze(5);
        assertTrue(balloonMode1.isFrozen());
    }

    @Test
    public void isFrozenReturnsFalseTest() {
        assertFalse(balloonMode1.isFrozen());
    }

    @Test
    public void decrementFreezeTimerTest() {
        balloonMode1.freeze(3);
        balloonMode1.decrementFreezeTimer();
        assertEquals(2, balloonMode1.getFreezeTimer());
    }



    //Slow test
    @Test
    public void slowSetsTest() {
        balloonMode1.slow(5, 0.5);
        assertEquals(5, balloonMode1.getSlowTimer());
    }

    @Test
    public void isSlowedReturnsTrueTest() {
        balloonMode1.slow(3, 0.5);
        assertTrue(balloonMode1.isSlowed());
    }

    @Test
    public void isSlowedReturnsFalseTest() {
        assertFalse(balloonMode1.isSlowed());
    }

    @Test
    public void decrementSlowTimerTest() {
        balloonMode1.slow(3, 0.5);
        balloonMode1.decrementSlowTimer();
        assertEquals(2, balloonMode1.getSlowTimer());
    }

    @Test
    public void getEffectiveSpeedNotSlowedTest() {
        assertEquals(1.0, balloonMode1.getEffectiveSpeed());
    }

    @Test
    public void getEffectiveSpeedSlowedTest() {
        balloonMode1.slow(5, 0.5);
        assertEquals(0.5, balloonMode1.getEffectiveSpeed());
    }



    // hit test
    @Test
    public void takeDamageReducesHpTest() {
        balloonMode1.takeDamage(1);
        assertEquals(4, balloonMode1.getHp());
    }

    @Test
    public void takeDamageReturnsTrueWhenDestroyedTest() {
        assertTrue(balloonMode1.takeDamage(100));
    }

    @Test
    public void takeDamageReturnsFalseWhenNotDestroyedTest() {
        assertFalse(balloonMode1.takeDamage(1));
    }



    // getters test
    @Test
    public void getGridPositionReturnsCorrectPositionTest() {
        Balloon balloon = new TestBalloon(new Position(5, 7), 100, 5.0);
        Position gridPos = balloon.getGridPosition();
        assertEquals(5, gridPos.getX());
        assertEquals(7, gridPos.getY());
    }

    @Test
    public void getXReturnsCorrectValueTest() {
        Balloon balloon = new TestBalloon(new Position(5, 10), 100, 5.0);
        assertEquals(5.0, balloon.getX());
    }

    @Test
    public void getYReturnsCorrectValueTest() {
        Balloon balloon = new TestBalloon(new Position(5, 10), 100, 5.0);
        assertEquals(10.0, balloon.getY());
    }

    @Test
    public void getHpReturnsCorrectValueTest() {
        Balloon balloon = new TestBalloon(startPos, 100, 5.0);
        assertEquals(100, balloon.getHp());
    }

    @Test
    public void getBaseSpeedReturnsCorrectValueTest() {
        Balloon balloon = new TestBalloon(startPos, 100, 7.5);
        assertEquals(7.5, balloon.getBaseSpeed());
    }

    @Test
    public void getPathIndexReturnsCorrectValueTest() {
        assertEquals(0, balloonMode1.getPathIndex());
    }

    @Test
    public void getDirectionReturnsCorrectValueTest() {
        Balloon balloon = new TestBalloon(startPos, 100, 5, Direction.LEFT);
        assertEquals(Direction.LEFT, balloon.getDirection());
    }
}
