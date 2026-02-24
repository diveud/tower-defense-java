package game;
import board.BoardRandom;
import board.BoardLinear;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WaveManagerTest {

    @Test
    void testInitialWaveNumber() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        assertEquals(0, manager.getCurrentWaveNumber());
    }
    @Test
    void testGenerateWave1() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(1);

        assertEquals(3, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }

    @Test
    void testGenerateWave3() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(3);

        assertEquals(9, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }
    @Test
    void testGenerateWave4IntroducesLevel2() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(4);

        assertEquals(8, wave.getRedBallonCount());
        assertEquals(1, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }

    @Test
    void testGenerateWave6() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(6);

        assertEquals(12, wave.getRedBallonCount());
        assertEquals(3, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
    }
    @Test
    void testGenerateWave7IntroducesLevel4() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(7);

        assertEquals(7, wave.getRedBallonCount());
        assertEquals(4, wave.getBlueBallonCount());
        assertEquals(1, wave.getGreenBallonCount());
    }

    @Test
    void testGenerateWave10() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = manager.generateWave(10);

        assertEquals(10, wave.getRedBallonCount());
        assertEquals(7, wave.getBlueBallonCount());
        assertEquals(4, wave.getGreenBallonCount());
    }

    @Test
    void testStartNextWaveIncrementsWaveNumber() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        manager.startNextWave();
        assertEquals(1, manager.getCurrentWaveNumber());

        manager.startNextWave();
        assertEquals(2, manager.getCurrentWaveNumber());
    }

    @Test
    void testPrepareWaveCreatesBalloonsToSpawn() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = new Wave(3, 2, 1);
        manager.prepareWave(wave);

        assertEquals(6, manager.getBalloonsToSpawnCount());
        assertTrue(manager.isSpawning());
    }

    @Test
    void testTickSpawnsBalloons() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = new Wave(2, 0, 0);
        manager.prepareWave(wave);

        assertEquals(0, board.getBalloons().size());

        manager.tick();
        assertEquals(1, board.getBalloons().size());

        manager.tick();
        manager.tick();    // SPAWN DELAY À (MODIFIÉ À 2)
        assertEquals(2, board.getBalloons().size());
    }

    @Test
    void testIsSpawningReturnsFalseWhenEmpty() {
        BoardRandom board = new BoardRandom(10, 10);
        WaveManager manager = new WaveManager(board);

        Wave wave = new Wave(1, 0, 0);
        manager.prepareWave(wave);

        assertTrue(manager.isSpawning());

        manager.tick();

        assertFalse(manager.isSpawning());
    }

    @Test
    void testMode2SpawnsBalloons() {
        BoardLinear board = new BoardLinear(10, 10,2);
        WaveManager manager = new WaveManager(board);

        manager.startNextWave();

        while (manager.isSpawning()) {
            manager.tick();
        }

        assertEquals(3, board.getBalloons().size());
    }

    @Test
    void testMode2BalloonsHaveDirections() {
        BoardLinear board = new BoardLinear(10, 10,2);
        WaveManager manager = new WaveManager(board);

        manager.startNextWave();
        manager.tick();

        assertNotNull(board.getBalloons().get(0).getDirection());
    }
}
