package game;

import balloon.Balloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import balloon.L1RedBalloon;
import board.Board;
import board.BoardRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import util.Direction;
import util.Position;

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
        this.spawnDelay = 2;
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
        int redBalloonCount = 0;
        int blueBalloonCount = 0;
        int greenBalloonCount = 0;

        if (waveNumber <= 3) {
            redBalloonCount = waveNumber * 3;
        } else if (waveNumber <= 6) {
            redBalloonCount = waveNumber * 2;
            blueBalloonCount = waveNumber - 3;
        } else {
            redBalloonCount = waveNumber;
            blueBalloonCount = (waveNumber - 3);
            greenBalloonCount = (waveNumber - 6);
        }

        return new Wave(redBalloonCount, blueBalloonCount, greenBalloonCount);
    }

        /**
     * Create a balloon of the specified level at the appropriate spawn position
     * @param level the balloon level (1, 2, or 4)
     * @return the created balloon
     */
    public Balloon createBalloon(int level) {

        double defaultSpeed = 1.0;

        if (board instanceof BoardRandom) {
            BoardRandom boardMode1 = (BoardRandom) board;
            Position startPos = boardMode1.getPath().get(0);

            switch (level) {
                case 1:
                    return new L1RedBalloon(startPos,defaultSpeed);
                case 2:
                    return new L2BlueBalloon(startPos, defaultSpeed);
                case 4:
                    return new L4GreenBalloon(startPos, defaultSpeed);
                default:
                    return new L1RedBalloon(startPos, defaultSpeed);
            }
        } else {
            Position spawnPos = getRandomEdgePosition();
            Direction direction = getDirectionForPosition(spawnPos);

            switch (level) {
                case 1:
                    return new L1RedBalloon(spawnPos, defaultSpeed, direction);
                case 2:
                    return new L2BlueBalloon(spawnPos,defaultSpeed, direction);
                case 4:
                    return new L4GreenBalloon(spawnPos,defaultSpeed, direction);
                default:
                    return new L1RedBalloon(spawnPos,defaultSpeed, direction);
            }
        }
    }

    /**
     * Get a random position on one of the board edges (Mode 2)
     * @return a position on the edge of the board
     */
    private Position getRandomEdgePosition() {
        int edge = random.nextInt(4);
        int x, y;

        switch (edge) {
            case 0: // Left edge
                x = 0;
                y = random.nextInt(board.getHeight());
                break;
            case 1: // Right edge
                x = board.getWidth() - 1;
                y = random.nextInt(board.getHeight());
                break;
            case 2: // Top edge
                x = random.nextInt(board.getWidth());
                y = 0;
                break;
            case 3: // Bottom edge
                x = random.nextInt(board.getWidth());
                y = board.getHeight() - 1;
                break;
            default:
                x = 0;
                y = 0;
        }

        return new Position(x, y);
    }

    /**
     * Get the direction a balloon should move based on its spawn position
     * @param pos the spawn position
     * @return the direction to move
     */
    private Direction getDirectionForPosition(Position pos) {
        if (pos.getX() == 0) {
            return Direction.RIGHT;
        } else if (pos.getX() == board.getWidth() - 1) {
            return Direction.LEFT;
        } else if (pos.getY() == 0) {
            return Direction.DOWN;
        } else {
            return Direction.UP;
        }
    }

        /**
     * Prepare the list of balloons to spawn for the given wave
     * @param wave the wave to prepare
     */
    public void prepareWave(Wave wave) {
        balloonsToSpawn.clear();

        for (int i = 0; i < wave.getRedBallonCount(); i++) {
            balloonsToSpawn.add(createBalloon(1));
        }
        for (int i = 0; i < wave.getBlueBallonCount(); i++) {
            balloonsToSpawn.add(createBalloon(2));
        }
        for (int i = 0; i < wave.getGreenBallonCount(); i++) {
            balloonsToSpawn.add(createBalloon(4));
        }

        ticksSinceLastSpawn = spawnDelay;
    }

    /**
     * Start the next wave by incrementing the wave number and preparing balloons
     */
    public void startNextWave() {
        currentWaveNumber++;
        Wave wave = generateWave(currentWaveNumber);
        prepareWave(wave);
    }

    /**
     * Process a game tick, spawning a balloon if the delay has elapsed
     */
    public void tick() {
        if (balloonsToSpawn.isEmpty()) {
            return;
        }

        ticksSinceLastSpawn++;

        if (ticksSinceLastSpawn >= spawnDelay) {
            Balloon balloon = balloonsToSpawn.remove(0);
            board.addBalloon(balloon);
            ticksSinceLastSpawn = 0;
        }
    }

       /**
     * Check if there are still balloons waiting to be spawned
     * @return true if spawning is in progress
     */
    public boolean isSpawning() {
        return !balloonsToSpawn.isEmpty();
    }

    /**
     * Get the current wave number
     * @return the current wave number
     */
    public int getCurrentWaveNumber() {
        return currentWaveNumber;
    }

    /**
     * Get the number of balloons still waiting to spawn
     * @return the count of balloons in the spawn queue
     */
    public int getBalloonsToSpawnCount() {
        return balloonsToSpawn.size();
    }
}
