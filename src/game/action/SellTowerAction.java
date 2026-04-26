package game.action;

import board.Board;
import tower.Tower;
import player.Player;

public class SellTowerAction implements Action {
    private Board board;
    private Tower tower;
    private Player player;

    public SellTowerAction(Board board, Tower tower, Player player) {
        this.board = board;
        this.tower = tower;
        this.player = player;
    }

    @Override
    public void execute() {
        board.removeTower(tower);

        int remboursement = 80;
        player.addMoney(remboursement);

        System.out.println("  [ACTION] " + tower.getClass().getSimpleName() + " a été vendue ! (Remboursement: +" + remboursement + "$)");
    }

    @Override
    public String toString() {
        return "Vendre " + tower.getClass().getSimpleName() + " en (" + tower.getPos().getX() + "," + tower.getPos().getY() + ")";
    }
}