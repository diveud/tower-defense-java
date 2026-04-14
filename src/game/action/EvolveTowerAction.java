package game.action;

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
        return "Évoluer " + tower.getClass().getSimpleName() + " en " + tower.getPos();
    }
}