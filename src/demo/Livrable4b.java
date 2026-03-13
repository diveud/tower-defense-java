package demo;

import balloon.Balloon;
import balloon.L1RedBalloon;
import balloon.L2BlueBalloon;
import balloon.L4GreenBalloon;
import board.BoardLinear;
import util.Direction;
import util.Position;
import java.util.List;
import java.util.Random;

/**
 * Livrable 3b — démo du mode 2 (BoardLinear) avec tours et tirs.
 * Usage : java demo.Livrable3b <largeur> <hauteur> <nbChemins>
 */
public class Livrable4b {

    public static void main(String[] args) {
        int width = 12, height = 8, nbPaths = 4;
        if (args.length >= 3) {
            width   = Integer.parseInt(args[0]);
            height  = Integer.parseInt(args[1]);
            nbPaths = Integer.parseInt(args[2]);
        } else {
            System.out.println("Usage: java demo.Livrable3b <largeur> <hauteur> <nbChemins>");
            System.out.println("Valeurs par défaut : 12 8 4");
        }
        if (nbPaths > (width * height)){
            System.out.println("Le nombre de chemins depase la limite");
            System.out.println("Utilisaton de valeur par defaut : 4");
            nbPaths = 4;
        }

        BoardLinear board = new BoardLinear(width, height, nbPaths);
        board.placeRandomTowers(2);

        System.out.println("--- Plateau initial ---");
        board.displayBoard();
        System.out.println("----------------------");

        List<Position>  starts     = board.getPathStarts();
        List<Direction> directions = board.getPathDirections();
        Random random = new Random();

        System.out.println("Création d'un ballon par chemin (" + nbPaths + " chemins)...");
        for (int i = 0; i < nbPaths; i++) {
            double speed = 0.3 + random.nextDouble() * 0.7;
            int type = random.nextInt(3);
            Balloon b;
            switch (type){
                case 0:  b = new L1RedBalloon(starts.get(i),  speed, directions.get(i)); break;
                case 1:  b = new L2BlueBalloon(starts.get(i), speed, directions.get(i)); break;
                default: b = new L4GreenBalloon(starts.get(i), speed, directions.get(i));
            }

            board.addBalloon(b);
            System.out.println(" -> Ballon " + (i + 1)
                    + " (niveau " + (type == 0 ? 1 : type == 1 ? 2 : 4) + ")"
                    + " direction=" + directions.get(i)
                    + " vitesse=" + String.format("%.2f", speed));
        }

        System.out.println("\n--- DÉBUT DE LA SIMULATION ---");
        board.displayBoard();

        int tickCount = 0;
        int maxTicks = 10000; // Sécurité anti-boucle infinie

        while (board.hasBalloonsRemaining() && tickCount < maxTicks) {
            tickCount++;
            board.tick();
            board.displayBoard();
        }

        System.out.println("--- FIN DE LA SIMULATION (Total ticks: " + tickCount + ") ---");
        if (tickCount >= maxTicks) {
            System.out.println("Arrêt forcé : simulation trop longue.");
        }
    }
}
