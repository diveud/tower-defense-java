package game.action;

import board.Board;
import tower.Tower;

/**
 * Action responsible for placing a specific tower on the game board.
 */
public class PlaceTowerAction implements Action {
    private final Board board;
    private final Tower tower;

    /**
     * Constructor for the placement action.
     * * @param board The game board where the tower will be added.
     * @param tower The tower instance to be placed.
     */
    public PlaceTowerAction(Board board, Tower tower) {
        this.board = board;
        this.tower = tower;
    }

    /**
     * Executes the action
     */
    public void execute() {
        board.addTower(tower);
        System.out.println("  [ACTION] Placed " + tower.getClass().getSimpleName() + " at " + tower.getPos());
    }

    /**
     * Returns a string representation of the sell action
     * @return A descriptive string of the action
     */
    public String toString() {
        return "Place " + tower.getClass().getSimpleName() + " at " + tower.getPos();
    }
}