package wave;
import board.BoardMode1;
import board.BoardMode2;
import game.Wave;
import game.WaveManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WaveManagerTest {

    @Test
    void testInitialWaveNumber() {
        BoardMode1 board = new BoardMode1(10, 10);
        WaveManager manager = new WaveManager(board);

        assertEquals(0, manager.getCurrentWaveNumber());
    }
    @Test
    void testGenerateWave1() {
        BoardMode1 board = new BoardMode1(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(1);

        assertEquals(3, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }

    @Test
    void testGenerateWave3() {
        BoardMode1 board = new BoardMode1(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(3);

        assertEquals(9, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }
    @Test
    void testGenerateWave4IntroducesLevel2() {
        BoardMode1 board = new BoardMode1(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(4);

        assertEquals(8, wave.getRedBallonCount());
        assertEquals(1, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }
}
