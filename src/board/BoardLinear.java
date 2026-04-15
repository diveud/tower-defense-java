package board;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import util.CellType;
import util.Direction;
import util.Position;


import balloon.Balloon;
import tower.BombTower;
import tower.Gorilla;
import tower.IceTower;
import tower.MonkeyTower;
import tower.NeedleTurret;
import tower.SlowTower;
import tower.SniperMonkey;
import tower.Tower;

public class BoardLinear  extends Board {

    // path start
    private List<Position> pathStarts;
    // path direction
    private List<Direction> pathDirections;

    public BoardLinear(int width, int height, int nbChemin) {
        super(width, height);
        this.pathStarts = new ArrayList<>();
        this.pathDirections = new ArrayList<>();
        initLinearPaths(nbChemin);
    }

    /**
     * initialise linear paths
     * @param nbChemin number of linear paths
     */
    public void initLinearPaths(int nbChemin) {
        Random random = new Random();
        List<Integer> rows = new ArrayList<>();
        List<Integer> cols = new ArrayList<>();
        int placed = 0;
        while (placed < nbChemin) {
            boolean isHorizontal = random.nextBoolean();
            
            if (isHorizontal) {
                int y = random.nextInt(height);
                if(!rows.contains(y)){
                    rows.add(y);
                    for (int x = 0; x < width; x++) {
                    getCell(new Position(x, y)).setType(CellType.PATH);
                    }
                    boolean leftRight = random.nextBoolean();
                    if (leftRight) {
                        pathStarts.add(new Position(0, y));
                        pathDirections.add(Direction.RIGHT);
                    } else {
                        pathStarts.add(new Position(width - 1, y));
                        pathDirections.add(Direction.LEFT);
                    }
                    placed++;
                }
                
            } else {
                int x = random.nextInt(width);
                if(!cols.contains(x)){
                    cols.add(x);
                    for (int y = 0; y < height; y++) {
                    getCell(new Position(x, y)).setType(CellType.PATH);
                    }
                    boolean upDown = random.nextBoolean();
                    if (upDown) {
                        pathStarts.add(new Position(x, 0));
                        pathDirections.add(Direction.DOWN);
                    } else {
                        pathStarts.add(new Position(x, height - 1));
                        pathDirections.add(Direction.UP);
                    }
                    placed++;
                }
            }
        }
    }
    
    public List<Position> getPathStarts() {
        return pathStarts; 
    }

    public List<Direction> getPathDirections() {
        return pathDirections; 
    }

    /**
     * Advance the game by one tick for Mode 2.
     * Each non-frozen balloon moves in its own direction.
     * @return the number of balloons that escaped
     */
    @Override
    public int tick() {
        attack();
        for (Balloon balloon : getBalloons()) {
            if (!balloon.isFrozen()) {
                balloon.move();
            }
        }

        updateBalloonTimers();

        return removeFinishedBalloons();
    }

    /**
     * Remove balloons that have exited the board
     * @return the number of balloons removed
     */
    @Override
    protected int removeFinishedBalloons() {
        int escaped = 0;
        Iterator<Balloon> iterator = getBalloons().iterator();
        while (iterator.hasNext()) {
            Balloon balloon = iterator.next();
            if (balloon.hasExitedBoard(width, height)) {
                iterator.remove();
                escaped++;
                System.out.println(t() + " Un ballon est sorti du plateau");
                if (this.player != null) {
                    this.player.loseLife();
                    System.out.println(t() + " -1 VIE ! (Restantes: " + this.player.getLives() + ")");
                }
            }
        }
        return escaped;
    }

    /**
     * return true if the wall should be open for the linear board
     */
    @Override
    public boolean openWall(int x, int y, String edge) {
        for (int i = 0; i < pathStarts.size(); i++) {
            Position start = pathStarts.get(i);
            Direction dir = pathDirections.get(i);

            if (dir == Direction.RIGHT && start.getY() == y) {
                if (edge.equals("LEFT") && x == 0){
                    return true;
                }  
                if (edge.equals("RIGHT") && x == width - 1) {
                    return true;
                }
            }
            if (dir == Direction.LEFT && start.getY() == y) {
                if (edge.equals("RIGHT") && x == width - 1){
                    return true;
                }
                if (edge.equals("LEFT") && x == 0) {
                    return true;
                }
            }
        
            if (dir == Direction.DOWN && start.getX() == x) {
                if (edge.equals("TOP") && y == 0) {
                    return true;
                } 
                if (edge.equals("BOTTOM") && y == height - 1){
                    return true;
                } 
            }
            if (dir == Direction.UP && start.getX() == x) {
                if (edge.equals("BOTTOM") && y == height - 1){
                    return true;
                }
                if (edge.equals("TOP") && y == 0){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Check if two cells are connected in a path
     */
    @Override
    protected boolean areConnectedInPath(int x1, int y1, int x2, int y2) {
        if (getCell(new Position(x1, y1)).getType() != CellType.PATH || 
            getCell(new Position(x2, y2)).getType() != CellType.PATH) {
            return false;
        }

        if (x1 == x2) {
            for (int i = 0; i < pathStarts.size(); i++) {
                if ((pathDirections.get(i) == Direction.DOWN || pathDirections.get(i) == Direction.UP) && pathStarts.get(i).getX() == x1) {
                    return true;
                }
            }
        }
        else if (y1 == y2) {
            for (int i = 0; i < pathStarts.size(); i++) {
                if ((pathDirections.get(i) == Direction.RIGHT || pathDirections.get(i) == Direction.LEFT) && pathStarts.get(i).getY() == y1) {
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
