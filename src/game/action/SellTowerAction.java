package game.action;

import board.Board;
import tower.Tower;
import player.Player;

/**
 * Action that represents selling a tower currently on the board
 * The tower is removed from the board, and the player receives a partial refund
 */
public class SellTowerAction implements Action {
    private Board board;
    private Tower tower;
    private Player player;

    /**
     * Constructs a SellTowerAction.
     * @param board The game board containing the tower
     * @param tower The tower to be sold
     * @param player The player who will receive the refund money
     */
    public SellTowerAction(Board board, Tower tower, Player player) {
        this.board = board;
        this.tower = tower;
        this.player = player;
    }


    /**
     * Executes the action: removes the tower from the board and adds the refund value to the player's balance
     */
    public void execute() {
        board.removeTower(tower);

        int remboursement = 80;
        player.addMoney(remboursement);

        System.out.println("  [ACTION] " + tower.getClass().getSimpleName() + " a été vendue ! (Remboursement: +" + remboursement + "$)");
    }


    /**
     * Returns a string representation of the sell action
     * @return A descriptive string of the action
     */
    public String toString() {
        return "Vendre " + tower.getClass().getSimpleName() + " en (" + tower.getPos().getX() + "," + tower.getPos().getY() + ")";
    }
}