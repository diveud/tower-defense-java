package game.action;

/**
 * Interface représentant une action exécutable sur le jeu.
 */
public interface Action {
    /** Exécute l'action */
    void execute();

    /**
     * Returns a human-readable description of the action,
     * mainly used by the ListChooser to display options.
     * * @return The description of the action.
     */
    String toString();
}