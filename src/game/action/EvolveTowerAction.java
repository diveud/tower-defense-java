package game.action;

import evolution.Evolution;
import player.Player;
import tower.Tower;
/**
 * Action responsible for applying the next available evolution to a tower.
 */
public class EvolveTowerAction implements Action {
    private Tower tower;
    private Player player;
    /**
     * Constructor for the evolution action.
     * * @param tower The tower to be upgraded.
     */
    public EvolveTowerAction(Tower tower, Player player) {

        this.tower = tower;
        this.player = player;
    }


    /**
     * Executes the action
     */
    public void execute() {

        if (!tower.getAvailableEvolutions().isEmpty()) {
            Evolution prochaineEvo = tower.getAvailableEvolutions().get(0);
            int cout = prochaineEvo.getCost();

            if (player.canAfford(cout)) {
                player.spendMoney(cout);
                boolean ok = tower.applyNextEvolution();
                if (ok) {
                    System.out.println("  [ACTION] " + tower.getClass().getSimpleName() + " a évolué : "
                            + tower.getLastAppliedEvolution().getName());
                } else {
                    System.out.println("  [Erreur] Fonds insuffisants pour cette évolution !");
                }
            }
        }
    }


    /**
     * Returns a string representation of the sell action
     * @return A descriptive string of the action
     */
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