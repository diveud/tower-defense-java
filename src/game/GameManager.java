package game;
import board.Board;
import game.action.Action;
import game.action.EvolveTowerAction;
import game.action.PlaceTowerAction;
import tower.Tower;
import util.CellType;
import util.Position;
import util.listchooser.ListChooser;

import java.util.ArrayList;
import java.util.List;

// ***********  À UTILISER POUR LES DERNIERS LIVRABLES   ***********
/**
 * Direct the game operations such as tower placement and evolution management, player's choices etc..
 * Use the Action Pattern and ListChooser interfaces.
 */
public class GameManager {
    private final Board board;
    private final ListChooser<Action> actionChooser;

    /**
     * Constructor for the GameManager.
     * * @param board The game board to manage.
     * @param actionChooser The selection strategy (Random or Interactive) for actions.
     */
    public GameManager(Board board, ListChooser<Action> actionChooser) {
        this.board = board;
        this.actionChooser = actionChooser;
    }

    // À UTILISER À L'INITIALISATION DU PLATEAU
    /**
     * Places 2 towers of each of the 7 types randomly on buildable cells using Actions.
     * This fulfills the requirement of using the Action implementation for placement.
     */
    public void placeInitialTowers() {
        System.out.println("\n--- Initial Tower Placement Phase ---");
        for (int type = 0; type < 7; type++) {
            for (int i = 0; i < 2; i++) {
                List<Action> validPlacements = new ArrayList<>();

                // Scan the board for all valid empty buildable cells
                for (int x = 0; x < board.getWidth(); x++) {
                    for (int y = 0; y < board.getHeight(); y++) {
                        Position pos = new Position(x, y);
                        // CellType.LAND is used as buildable surface based on board implementation
                        if (board.getCell(pos).getType() == CellType.LAND && !board.hasTower(x, y)) {
                            Tower t = createTowerByType(type, pos);
                            validPlacements.add(new PlaceTowerAction(board, t));
                        }
                    }
                }

                // Use the ListChooser to select one placement action randomly
                Action selectedAction = actionChooser.choose("Select a location to place a tower:", validPlacements);
                if (selectedAction != null) {
                    selectedAction.execute();
                }
            }
        }
    }

    // POUR LES MANCHES 1 À 5
    /**
     * Identifies all towers capable of evolving and executes one random evolution action.
     * Used for rounds 1 to 5.
     */
    public void applyRandomEvolution() {
        List<Action> evolutionOptions = new ArrayList<>();

        for (Tower t : board.getTowers()) {
            // Check if tower has available evolution paths remaining
            if (!t.availableEvolutionsIsEmpty()) {
                evolutionOptions.add(new EvolveTowerAction(t));
            }
        }

        Action selectedAction = actionChooser.choose("Choose a tower to evolve:", evolutionOptions);
        if (selectedAction != null) {
            selectedAction.execute();
        } else {
            System.out.println("  [INFO] No evolutions possible this round.");
        }
    }
}
