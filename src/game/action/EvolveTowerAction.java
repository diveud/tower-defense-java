package game.action;

import evolution.Evolution;
import tower.Tower;
/**
 * Action responsible for applying the next available evolution to a tower.
 */
public class EvolveTowerAction implements Action {
    private Tower tower;

    /**
     * Constructor for the evolution action.
     * * @param tower The tower to be upgraded.
     */
    public EvolveTowerAction(Tower tower) {
        this.tower = tower;
    }

    @Override
    public void execute() {
        boolean ok = tower.applyNextEvolution();
        if (ok) {
            System.out.println("  [ACTION] " + tower.getClass().getSimpleName() + " a évolué : "
                    + tower.getLastAppliedEvolution().getName());
        }
    }

    @Override
    public String toString() {
        int cout = 0;
        String nomEvolution = "Max";

        if (!tower.getAvailableEvolutions().isEmpty()) {
            Evolution prochaineEvo = tower.getAvailableEvolutions().get(0);

            cout = prochaineEvo.getCost();
            nomEvolution = prochaineEvo.getName();
        }

        return "évoluer " + tower.getClass().getSimpleName() + " en (" + tower.getPos().getX() + "," + tower.getPos().getY() + ") -> " + nomEvolution + " (cost: " + cout + "$)";
    }
}