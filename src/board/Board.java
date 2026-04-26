package board;
import balloon.Balloon;
import java.util.*;
import projectile.Projectile;
import tower.Tower;
import util.CellType;
import util.Position;
import player.Player;

public abstract class Board {

    // Board dimensions
    protected int width;
    protected int height;
    // array representing the grid of Cells
    private final Cell[][] grid;

    // List of Balloon present on the board
    private final ArrayList<Balloon> balloons = new ArrayList<>();

    // List of Towers
    private final ArrayList<Tower> towers = new ArrayList<>();

    // List of every present projectile
    private final ArrayList<Projectile> projectiles = new ArrayList<>();
    // Current tick counter
    protected int tickCount = 0;

    protected Player player;

    /**
     * Create a Board with given width and height, all Cells are initialized as LAND
     * @param width , the width of the board
     * @param height , the height of the board
     */
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Cell[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Cell(new Position(x, y), CellType.LAND);
            }
        }
    }

     /**
     * Advance the game by one tick:
     * - frozen balloons decrement their timer
     * - non-frozen balloons move
     * - balloons that finished their trajectory are removed
     * @return the number of balloons that escaped (finished their trajectory)
     */
    public abstract int tick();

    /**
     * Update all balloon timers and move non-frozen balloons
     * Subclasses call this then handle movement in their own tick()
     */
    protected void updateBalloonTimers() {
        for (Balloon balloon : balloons) {
            boolean wasFrozen = balloon.isFrozen();
            balloon.updateTimers();

            if (wasFrozen && !balloon.isFrozen()) {
                System.out.println(t() + " Un ballon a redémarré");
            }
        }
    }

    /**
     * Remove balloons that have finished their trajectory
     * @return the number of balloons removed (escaped)
     */
    protected abstract int removeFinishedBalloons();

    /**
     * Check if there are still balloons on the board
     * @return true if balloons remain, false otherwise
     */
    public boolean hasBalloonsRemaining() {
        return !balloons.isEmpty();
    }

    /**
     * Get the Cell at a given position
     * @param pos , the position of the cell
     * @return the Cell at the given position
     */
    public Cell getCell(Position pos) {
        if (!isPositionValid(pos)) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        return this.grid[pos.getX()][pos.getY()];
    }

    /**
     * Check if two cells are connected in a path
     */
    protected abstract boolean areConnectedInPath(int x1, int y1, int x2, int y2);

    /**
     * return true if the wall should be open
     * @param edge edge
     */
    public abstract boolean openWall(int x, int y, String edge);

    /**
     * Display the board in the console
     */
    public void displayBoard() {
        System.out.print("   ");
        for (int x = 0; x < width; x++) {
            if (x < 10) {
                System.out.print("  " + x + " ");
            } else {
                System.out.print(" " + x + " ");
            }
        }
        System.out.println();

        for (int y = 0; y < height; y++) {
            System.out.print("   ");
            for (int x = 0; x < width; x++) {
                System.out.print("+");
                boolean topWall = true;
                if (y == 0 && openWall(x, y, "TOP")) {
                    topWall = false;
                } else if (y > 0 && this.areConnectedInPath(x, y, x, y-1)) {
                    topWall = false;
                }
                System.out.print(topWall ? "---" : "   ");
            }
            System.out.println("+");

            if (y < 10) {
                System.out.print(" " + y + " ");
            } else {
                System.out.print(y + " ");
            }

            for (int x = 0; x < width; x++) {
                boolean leftWall = true;

                if (x == 0 && openWall(x, y, "LEFT")) {
                    leftWall = false;
                } else if (x > 0 && this.areConnectedInPath(x, y, x-1, y)) {
                    leftWall = false;
                }

                System.out.print(leftWall ? "|" : " ");

                if (hasBalloon(x, y)) {
                    System.out.print(" B ");
                } else if (hasTower(x, y)) {
                    System.out.print(" T ");
                } else if (grid[x][y].getType() == CellType.PATH) {
                    System.out.print("   ");
                } else {
                    System.out.print(" . ");
                }
            }

            boolean rightWall = true;
            if (openWall(width - 1, y, "RIGHT")) {
                rightWall = false;
            }
            System.out.println(rightWall ? "|" : " ");
        }

        System.out.print("   ");
        for (int x = 0; x < width; x++) {
            System.out.print("+");
            boolean bottomWall = true;
            if (openWall(x, height - 1, "BOTTOM")) {
                bottomWall = false;
            }
            System.out.print(bottomWall ? "---" : "   ");
        }
        System.out.println("+");
    }



    /**
     * Check if a given position is valid on the board
     * @param pos , the position to check
     * @return true if the position is valid, false otherwise
     */
    public boolean isPositionValid(Position pos) {
        return pos.getX() >= 0 && pos.getX() < width && pos.getY() >= 0 && pos.getY() < height;
    }

    /**
     * Add a Balloon to the board
     * @param balloon , the balloon to add
     * @return true if ballon can be placed
     */
    public boolean addBalloon(Balloon balloon) {
        if (balloons.size() < 100) {
            this.balloons.add(balloon);
            return true;
        } else {
            System.out.println("LIMITE 100 BALLONS PAR PLATEAU");
            return false;
        }
    }

    /**
     * Remove a Balloon from the board
     * @param balloon , the balloon to remove
     */
    public void removeBalloon(Balloon balloon) {
        this.balloons.remove(balloon);
    }

    /**
     * Get the list of Balloons present on the board
     * @return the list of Balloons
     */
    public ArrayList<Balloon> getBalloons() {
        return balloons;
    }


    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    /**
     * return true if position has balloon
     * @return true if position has balloon
     */
    private boolean hasBalloon(int x, int y) {
        for (Balloon b : balloons) {
            if ((int)b.getX() == x && (int)b.getY() == y) {
                return true;
            }
        }
        return false;
    }

    /**
     * Count ballons at coordinates
     * @param x x coordinate
     * @param y y coordinate
     * @return amount of balloons
     */
    public int countBalloons(int x, int y) {
        int cpt = 0;
        for (Balloon b : balloons) {
            if ((int) b.getX() == x && (int) b.getY() == y) {
                cpt++;
            }
        }
        return cpt;
    }

    /**
     * ticks en ms
     * @return ticks en ms
     */
    protected String t() {
        return "[t = " + (tickCount * 100) + "ms]";
    }

    /**
     * add a tower to board
     * @param t
     */
    public void addTower(Tower t) {
        this.towers.add(t);
    }

    /**
     * return true if board has tower
     * @param x coordinate
     * @param y coordinate
     * @return true if board has tower
     */
    public boolean hasTower(int x, int y) {
        for (Tower t : towers) {
            if ((int)t.getPos().getX() == x && (int)t.getPos().getY() == y) return true;
        }
        return false;
    }

    /**
     * Let all towers fire, move projectiles, then detect and print events:
     * touché, détruit, arrêté (freeze), ralenti (slow).
     */
    protected void attack() {
        tickCount++;

        for (Tower t : towers) {
            Projectile p = t.tick(getBalloons(), tickCount);
            if (p != null) {
                this.projectiles.add(p);
            }
        }

        // balloon states before projectiles move
        Map<Balloon, Integer> hpBefore     = new HashMap<>();
        Map<Balloon, Boolean> frozenBefore = new HashMap<>();
        Map<Balloon, Boolean> slowedBefore = new HashMap<>();
        for (Balloon b : balloons) {
            hpBefore.put(b, b.getHp());
            frozenBefore.put(b, b.isFrozen());
            slowedBefore.put(b, b.isSlowed());
        }

        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.move(getBalloons());
            if (p.hasHit()) {
                it.remove();
            }
        }

        // Detect events by comparing states
        Iterator<Balloon> itBalloon = balloons.iterator();
        while (itBalloon.hasNext()) {
            Balloon b = itBalloon.next();
            if (b.getHp() <= 0) {
                itBalloon.remove();
                System.out.println(t() + " Un ballon a été détruit !");

                if (this.player != null) {
                    this.player.addMoney(10);
                    System.out.println(t() + " +10$ ! (Total: " + this.player.getMoney() + "$)");
                }
            } else {
                if (hpBefore.containsKey(b) && b.getHp() < hpBefore.get(b)) {
                    System.out.println(t() + " Un ballon a été touché !");
                }
                if (!frozenBefore.getOrDefault(b, false) && b.isFrozen()) {
                    System.out.println(t() + " Un ballon a été arrêté !");
                }
                if (!slowedBefore.getOrDefault(b, false) && b.isSlowed()) {
                    System.out.println(t() + " Un ballon a été ralenti !");
                }
            }
        }
    }


    /**
     * Remove all balloons from the board (use between rounds).
     */
    public void clearBalloons() {
        balloons.clear();
    }

    /**
     * Remove all projectiles from the board (use between rounds).
     */
    public void clearProjectiles() {
        projectiles.clear();
    }

    /**
     * Reset the tick counter to 0 (use between rounds).
     */
    public void resetTickCount() {
        tickCount = 0;
    }
    /**
     * Place amountPerType towers of each of the 7 types on random buildable cells.
     * @param amountPerType number of towers to place per tower type
     */
    protected abstract void placeRandomTowers(int amountPerType);

    public ArrayList<Tower> getTowers(){
        return towers;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * remove a tower from board
     * @param t the tower to remove
     */
    public void removeTower(Tower t) {
        this.towers.remove(t);
    }
}
