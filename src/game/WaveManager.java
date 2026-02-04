package game;

import balloon.Balloon;
import board.Board;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Manages wave generation and balloon spawning for the tower defense game.
 * Handles progressive difficulty and spawning balloons at appropriate positions.
 */
public class WaveManager {

    private final Board board;
    private int currentWaveNumber;
    private final Random random;
    private final List<Balloon> balloonsToSpawn;
    private final int spawnDelay;
    private int ticksSinceLastSpawn;

    /**
     * Create a WaveManager with a custom spawn delay
     * @param board the game board
     */
    public WaveManager(Board board) {
        this.board = board;
        this.currentWaveNumber = 0;
        this.random = new Random();
        this.balloonsToSpawn = new ArrayList<>();
        this.spawnDelay = 5;
        this.ticksSinceLastSpawn = 0;
    }

     /**
     * Generate a wave based on the wave number with progressive difficulty
     * - Waves 1-3: only BalloonLevel1 (quantity = wave * 3)
     * - Waves 4-6: BalloonLevel1 + BalloonLevel2 introduced
     * - Waves 7+: all types, increasing quantity
     * @param waveNumber the wave number (1-based)
     * @return the generated Wave
     */
    public Wave generateWave(int waveNumber) {
        int level1Count = 0;
        int level2Count = 0;
        int level4Count = 0;

        if (waveNumber <= 3) {
            level1Count = waveNumber * 3;
        } else if (waveNumber <= 6) {
            level1Count = waveNumber * 2;
            level2Count = waveNumber - 3;
        } else {
            level1Count = waveNumber;
            level2Count = (waveNumber - 3);
            level4Count = (waveNumber - 6);
        }

        return new Wave(level1Count, level2Count, level4Count);
    }

}