package game;
import util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
public class WaveTest {

    @Test
    void testWaveInitializationAndGetters() {
        Wave wave = new Wave(5, 3, 2);

        assertEquals(5, wave.getRedBallonCount(), "Le nombre de ballons rouges devrait être 5");
        assertEquals(3, wave.getBlueBallonCount(), "Le nombre de ballons bleus devrait être 3");
        assertEquals(2, wave.getGreenBallonCount(), "Le nombre de ballons verts devrait être 2");
    }

    @Test
    void testGetTotalCount() {
        Wave wave = new Wave(5, 3, 2);
        assertEquals(10, wave.getTotalCount(), "Le total devrait être la somme des trois types");
    }

    @Test
    void testEmptyWave() {
        Wave wave = new Wave(0, 0, 0);

        assertEquals(0, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(0, wave.getGreenBallonCount());
        assertEquals(0, wave.getTotalCount());
    }

    @Test
    void testWaveWithSingleType() {
        // Cas où il n'y a que des ballons verts
        Wave wave = new Wave(0, 0, 10);

        assertEquals(0, wave.getRedBallonCount());
        assertEquals(0, wave.getBlueBallonCount());
        assertEquals(10, wave.getGreenBallonCount());
        assertEquals(10, wave.getTotalCount());
    }
}
