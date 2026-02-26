package board;
import projectile.Projectile;
import balloon.Balloon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import tower.Tower;
import tower.MonkeyTower;
import tower.NeedleTurret;
import tower.SniperMonkey;
import tower.BombTower;
import tower.Gorilla;
import tower.IceTower;
import tower.SlowTower;
import util.CellType;
import util.Position;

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
                System.out.println("[t=" + tickCount + "] Un ballon a redémarré");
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
        for (int y = 0; y < height; y++) {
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
        int x = (int) balloon.getX();
        int y = (int) balloon.getY();

        if (countBalloons(x, y) < 10) {
            this.balloons.add(balloon);
            return true;
        } else {
            System.out.println("La case de départ contient déjà 10 ballons (limite 10 par case)");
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
     * Let all towers fire, then remove destroyed balloons.
     */
    protected void attack() {
        tickCount++;

        //on ajoute les projectiles sur le board
        for (Tower t : towers) {
            Projectile p = t.tick(getBalloons(), tickCount);
            if (p != null) {
                this.projectiles.add(p);
            }
        }

        // on deplace les projectiles
        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.move(getBalloons());
            // on retire le projectile quand il a finit
            if (p.hasHit()) {
                it.remove();
            }
        }

        // on enlève les ballons qui ont éclaté
        Iterator<Balloon> itBalloon = balloons.iterator();
        while (itBalloon.hasNext()) {
            Balloon b = itBalloon.next();
            if (b.getHp() <= 0) {
                itBalloon.remove();
                System.out.println("[t=" + tickCount + "] Un ballon a été détruit ! Ballons restant : " + balloons.size());
            }
        }
    }
    /**
     * Place amountPerType towers of each of the 7 types on random buildable cells.
     * @param amountPerType number of towers to place per tower type
     */
    public void placeRandomTowers(int amountPerType) {
        Random random = new Random();
        for (int type = 0; type < 7; type++) {
            int placed = 0;
            int attempts = 0;
            while (placed < amountPerType && attempts < 10000) {
                attempts++;
                int x = random.nextInt(width);
                int y = random.nextInt(height);
                Position pos = new Position(x, y);
                if (getCell(pos).isBuildable()) {
                    Tower t;
                    switch (type) {
                        case 0:  t = new MonkeyTower(pos);  break;
                        case 1:  t = new NeedleTurret(pos); break;
                        case 2:  t = new SniperMonkey(pos); break;
                        case 3:  t = new BombTower(pos);    break;
                        case 4:  t = new Gorilla(pos);      break;
                        case 5:  t = new IceTower(pos);     break;
                        default: t = new SlowTower(pos);    break;
                    }
                    addTower(t);
                    placed++;
                }
            }
        }
    }
}
