package evolution;

import tower.Tower;

public class StatEvolution extends Evolution {

    private double rangeMultiplieur;

    private double cadenceMultiplieur;

    private int damageBonus;

    public StatEvolution(String name, int cost, double rangeMultiplieur, double cadenceMultiplieur, int damageBonus){
        super(name, cost);
        this.rangeMultiplieur = rangeMultiplieur;
        this.cadenceMultiplieur = cadenceMultiplieur;
        this.damageBonus = damageBonus;
    }

    public void apply(Tower tower){
        tower.setRange(tower.getRange() * this.rangeMultiplieur);
        tower.setCadence((int) (tower.getCadence() * this.cadenceMultiplieur));
        tower.setDamage(tower.getDamage() + this.damageBonus);

    }

    public void revert(Tower tower){
        tower.setRange(tower.getRange() / this.rangeMultiplieur);
        tower.setCadence((int) (tower.getCadence() / this.cadenceMultiplieur));
        tower.setDamage(tower.getDamage() - this.damageBonus);
    }



}
