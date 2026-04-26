package game;
import board.Board;
import game.action.*;
import player.Player;
import tower.*;
import util.CellType;
import util.Position;
import util.listchooser.ListChooser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import evolution.Evolution;

// ***********  À UTILISER POUR LES DERNIERS LIVRABLES   ***********
/**
 * Direct the game operations such as tower placement and evolution management, player's choices etc..
 * Use the Action Pattern and ListChooser interfaces.
 */
public class GameManager {
    private final Board board;
    private final ListChooser<Action> actionChooser;
    private  Player player;

    /**
     * Constructor for the GameManager.
     * * @param board The game board to manage.
     * @param actionChooser The selection strategy (Random or Interactive) for actions.
     */
    public GameManager(Board board, ListChooser<Action> actionChooser, Player player) {
        this.board = board;
        this.actionChooser = actionChooser;
        this.player = player;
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
    public void applyEvolution() {
        List<Action> evolutionOptions = new ArrayList<>();

        for (Tower t : board.getTowers()) {
            if (!t.availableEvolutionsIsEmpty()) {
                int cout = t.getAvailableEvolutions().get(0).getCost();
                if (player.canAfford(cout)) {
                    evolutionOptions.add(new EvolveTowerAction(t, player));
                }
            }
        }
        if (evolutionOptions.isEmpty()) {
            System.out.println("  [INFO] Aucune évolution abordable ou disponible pour le moment.");
            return;
        }
        Action selectedAction = actionChooser.choose("Choose a tower to evolve:", evolutionOptions);
        if (selectedAction != null) {
            selectedAction.execute();
        }
    }

    // POUR LES MANCHES 6 À 10
    /**
     * Identifies all towers with active evolutions and executes one random revert action.
     * Used for rounds 6 to 10.
     */
    public void revertEvolution() {
        List<Action> revertOptions = new ArrayList<>();

        for (Tower t : board.getTowers()) {
            // Only consider towers that currently have at least one applied evolution
            if (!t.getAppliedEvolutions().isEmpty()) {
                revertOptions.add(new RevertEvolutionAction(t,player));
            }
        }

        Action selectedAction = actionChooser.choose("Choose a tower to downgrade:", revertOptions);
        if (selectedAction != null) {
            selectedAction.execute();
        } else {
            System.out.println("  [INFO] No towers currently have evolutions to remove.");
        }
    }

    /**
     * Prints the current evolution status of all towers on the board.
     */
    public void displayEvolutions() {
        System.out.println("--- Current Tower Status (Evolutions) ---");
        for (Tower t : board.getTowers()) {
            List<Evolution> applied = t.getAppliedEvolutions();
            String evolutionsList = applied.isEmpty() ? "none"
                    : applied.stream().map(Evolution::getName).collect(Collectors.joining(", "));
            System.out.println("  [" + t.getClass().getSimpleName() + " at " + t.getPos() + "] active upgrades: " + evolutionsList);
        }
    }

    /**
     * Factory method to instantiate towers based on an integer type.
     * * @param type Integer from 0 to 6 representing tower types.
     * @param pos The position for the new tower.
     * @return A concrete Tower instance.
     */
    private Tower createTowerByType(int type, Position pos) {
        switch (type) {
            case 0: return new MonkeyTower(pos);
            case 1: return new NeedleTurret(pos);
            case 2: return new SniperMonkey(pos);
            case 3: return new BombTower(pos);
            case 4: return new Gorilla(pos);
            case 5: return new IceTower(pos);
            default: return new SlowTower(pos);
        }
    }

    public void sellTower() {
        List<Action> sellOptions = new ArrayList<>();

        for (Tower t : board.getTowers()) {
            sellOptions.add(new SellTowerAction(board, t, player));
        }

        if (sellOptions.isEmpty()) {
            System.out.println("  [INFO] Vous n'avez aucune tour à vendre pour le moment !");
            return;
        }

        Action selectedAction = actionChooser.choose("Choose a tower to sell:", sellOptions);
        if (selectedAction != null) {
            selectedAction.execute();
        }
    }
}
