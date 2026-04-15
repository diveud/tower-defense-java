package board;

import balloon.Balloon;
import tower.BombTower;
import tower.Gorilla;
import tower.IceTower;
import tower.MonkeyTower;
import tower.NeedleTurret;
import tower.SlowTower;
import tower.SniperMonkey;
import tower.Tower;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import util.CellType;
import util.Position;

public class BoardRandom extends Board {

    // Random generator for path generation
    private final Random random = new Random();
    // List to store the path positions
    protected List<Position> path;

    /**
     * Create a BoardMode1 with given width and height
     * @param width , the width of the board
     * @param height , the height of the board
     */
    public BoardRandom(int width, int height) {
        super(width, height);

        initPath();
    }

        /**
     * Advance the game by one tick for Mode 1.
     * Each non-frozen balloon moves along the shared path.
     * @return the number of balloons that escaped
     */
    @Override
    public int tick() {
        attack();
        for (Balloon balloon : getBalloons()) {
            if (!balloon.isFrozen()) {
                balloon.move(path);
            }
        }
        updateBalloonTimers();
        return removeFinishedBalloons();
    }

    /**
     * Remove balloons that have reached the end of the path
     * @return the number of balloons removed
     */
    @Override
    protected int removeFinishedBalloons() {
        int escaped = 0;
        Iterator<Balloon> iterator = getBalloons().iterator();
        while (iterator.hasNext()) {
            Balloon balloon = iterator.next();
            if (balloon.hasFinishedPath(path.size())) {
                iterator.remove();
                escaped++;
                System.out.println(t() + "Un ballon est sorti du plateau");
                if (this.player != null) {
                    this.player.loseLife();
                    System.out.println(t() + " -1 VIE ! (Restantes: " + this.player.getLives() + ")");
                }
            }
        }
        return escaped;
    }

    /**
     * Initialize the path from left to right edge
     */
    public void initPath(){
        this.path = new ArrayList<>();

        // Start from a random position on the left edge
        int startY = random.nextInt(this.height);
        Position current = new Position(0, startY);
        path.add(current);

        // Generate path until reaching the right edge
        while (current.getX() < this.width - 1) {
            List<Position> neighboursCell = new ArrayList<>();

            // Right (x + 1)
            addIfValid(neighboursCell, new Position(current.getX() + 1, current.getY()));
            // Top (y - 1)
            addIfValid(neighboursCell, new Position(current.getX(), current.getY()-1));
            // Bot (y + 1)
            addIfValid(neighboursCell, new Position(current.getX(), current.getY()+1));

            // If no valid neighbours, restart path generation
            if (neighboursCell.isEmpty()) {
                initPath();
                return;
            }

            // Choose a random neighbour
            current = neighboursCell.get(random.nextInt(neighboursCell.size()));
            path.add(current);
        }
        // Put path cells type to PATH
        for (Position pos : path) {
            this.getCell(pos).setType(CellType.PATH);
        }
    }

    /**
     * Add position to list if it's valid
     * @param list , the list to add to
     * @param pos , the position to check and add
     */
    private void addIfValid(List<Position> list, Position pos) {
        if (isPositionValid(pos) && !list.contains(pos) && !path.contains(pos)) {
            list.add(pos);
        }
    }

    /**
     * Get the generated path
     * @return list of Positions representing the path
     */
    public List<Position> getPath() {
        return path;
    }

    /**
     * return true if the wall should be open for the random board
     */
    @Override
    public boolean openWall(int x, int y, String edge) {
        if (path == null || path.isEmpty()){
            return false;
        }
        Position start = path.get(0);
        Position end = path.get(path.size() - 1);
        
        if (edge.equals("LEFT") && start.getX() == x && start.getY() == y){
            return true;
        }
        if (edge.equals("RIGHT") && end.getX() == x && end.getY() == y){
            return true;
        } 
        
        return false;
    }

    /**
     * Check if two cells are connected in a path
     */
    @Override
    protected boolean areConnectedInPath(int x1, int y1, int x2, int y2) {
        if (path != null) {
            for (int i = 0; i < path.size() - 1; i++) {
                Position curr = path.get(i);
                Position next = path.get(i + 1);
                if ((curr.getX() == x1 && curr.getY() == y1 && next.getX() == x2 && next.getY() == y2) ||
                    (curr.getX() == x2 && curr.getY() == y2 && next.getX() == x1 && next.getY() == y1)) {
                    return true;
                }
            }
        }
        return false;
    }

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