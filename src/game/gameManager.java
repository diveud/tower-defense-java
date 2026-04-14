package game;
import board.Board;
import evolution.Evolution;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import tower.Tower;

public class gameManager {
    Board board;

    public gameManager(Board board){
        this.board = board;
    }

    public void applyEvolutions() {
        for (Tower t : board.getTowers()) {
            boolean ok = t.applyNextEvolution();
            if (ok) {
                System.out.println("  [" + t.getClass().getSimpleName()
                        + "] Evolution appliquée : " + t.getLastAppliedEvolution().getName());
            }
        }
    }

    public void revertEvolutions() {
        for (Tower t : board.getTowers()) {
            Evolution last = t.getLastAppliedEvolution();
            boolean ok = t.removeLastEvolution();
            if (ok && last != null) {
                System.out.println("  [" + t.getClass().getSimpleName()
                        + "] Evolution retirée : " + last.getName());
            }
        }
    }

    public void displayEvolutions() {
        for (Tower t : board.getTowers()) {
            List<Evolution> applied = t.getAppliedEvolutions();
            String evos = applied.isEmpty() ? "aucune"
                    : applied.stream().map(Evolution::getName).collect(Collectors.joining(", "));
            System.out.println("  [" + t.getClass().getSimpleName() + "] Evolutions actives : " + evos);
        }
    }
    private void applicableEvolution(Tower t ){
        System.out.println("Voici les évolutions applicables pour [" + t.getClass().getSimpleName() + "]: \n\t");
        for(Evolution e : t.getAvailableEvolutions()){
            System.out.println("- " + e.getName() + "\n\t" );
        }
    }
    public void displayTowerForEvolution(){
        System.out.println("Choisisser une tour à améliorer parmis les suivante : \n\t");
        int i = 1;
        for (Tower t : board.getTowers()){
            if (!(t.availableEvolutionsIsEmpty())){
                System.out.println("- " + t.getClass().getSimpleName() + " : " + i);
            }
            i++;
        }
        Scanner choosenTower = new Scanner( System.in );
        System.out.print( "Veuillez saisir le chiffre de la tour à améliorer : " );
        int a = choosenTower.nextInt();

    }
}
