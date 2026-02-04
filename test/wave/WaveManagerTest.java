package wave;
import board.BoardMode1;
import board.BoardMode2;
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
}
