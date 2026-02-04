package demo;

import board.BoardMode1;

public class Livrable2a {

    public static void main(String[] args) {
        // 1. Vérification des arguments
        if (args.length < 3) {
            System.out.println("Usage: java Livrable2a <largeur> <hauteur> <nbBallons>");
            // Valeurs par défaut pour tester si pas d'arguments
            System.out.println("Utilisation des valeurs par défaut : 10 10 3");
            args = new String[]{"10", "10", "3"};
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);
        int nbBalloons = Integer.parseInt(args[2]);

        BoardMode1 board1 = new BoardMode1(width,height);
        board1.displayBoard();

    }
}
