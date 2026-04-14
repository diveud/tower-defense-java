package game.action;

import tower.Tower;
import evolution.Evolution;

/**
 * Action responsible for removing the most recently applied evolution from a tower.
 */
public class RevertEvolutionAction implements Action {
    private final Tower tower;

    /**
     * Constructor for the revert action.
     * * @param tower The tower from which an evolution will be removed.
     */
    public RevertEvolutionAction(Tower tower) {
        this.tower = tower;
    }

    @Override
    public void execute() {
        Evolution lastEvo = tower.getLastAppliedEvolution();
        boolean success = tower.removeLastEvolution();
        if (success && lastEvo != null) {
            System.out.println("  [ACTION] Removed evolution " + lastEvo.getName() + " from " + tower.getClass().getSimpleName());
        }
    }

    @Override
    public String toString() {
        return "Remove evolution from " + tower.getClass().getSimpleName() + " at " + tower.getPos();
    }
}