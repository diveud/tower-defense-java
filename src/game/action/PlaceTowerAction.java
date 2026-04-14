package game.action;

import board.Board;
import tower.Tower;

public class PlaceTowerAction implements Action {
    private Board board;
    private Tower tower;

    public PlaceTowerAction(Board board, Tower tower) {
        this.board = board;
        this.tower = tower;
    }

    @Override
    public void execute() {
        board.addTower(tower);
        System.out.println("  [ACTION] Placement de " + tower.getClass().getSimpleName() + " en " + tower.getPos());
    }

    @Override
    public String toString() {
        return "Placer " + tower.getClass().getSimpleName() + " en " + tower.getPos();
    }
}