package game.action;

import tower.Tower;
import evolution.Evolution;
import player.Player; // Ne pas oublier d'importer le Player !

/**
 * Action responsible for removing the most recently applied evolution from a tower.
 */
public class RevertEvolutionAction implements Action {
    private final Tower tower;
    private final Player player;

    /**
     * Constructor for the revert action.
     * @param tower The tower from which an evolution will be removed.
     * @param player The player to refund.
     */
    public RevertEvolutionAction(Tower tower, Player player) {
        this.tower = tower;
        this.player = player;
    }

    /**
     * Executes the action
     */
    public void execute() {
        Evolution lastEvo = tower.getLastAppliedEvolution();
        boolean success = tower.removeLastEvolution();

        if (success && lastEvo != null) {
            int remboursement = 80;
            player.addMoney(remboursement);

            System.out.println("  [ACTION] Removed evolution " + lastEvo.getName() +
                    " from " + tower.getClass().getSimpleName() +
                    " (Remboursement: +" + remboursement + "$)");
        }
    }

    /**
     * Returns a string representation of the sell action
     * @return A descriptive string of the action
     */
    public String toString() {
        return "Remove evolution from " + tower.getClass().getSimpleName() + " at " + tower.getPos();
    }
}