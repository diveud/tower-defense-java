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
}