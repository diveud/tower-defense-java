package evolution;

import tower.Tower;

/**
 * Represents an evolution that modifies the numerical statistics of a Tower.
 * This can include increasing the tower's range, fire rate (cadence), and damage.
 */
public class StatEvolution extends Evolution {

    /** The multiplier applied to the tower's range (e.g., 1.5 for a 50% increase) */
    private double rangeMultiplieur;

    /** The multiplier applied to the tower's firing delay (e.g., 0.8 to shoot 25% faster) */
    private double cadenceMultiplieur;

    /** The flat bonus added to the tower's damage */
    private int damageBonus;

    /**
     * Create a StatEvolution with specific multipliers and bonuses.
     * * @param name               the name of the evolution
     * @param cost               the purchase cost of the evolution
     * @param rangeMultiplieur   the multiplier for the tower's range (1.0 = no change)
     * @param cadenceMultiplieur the multiplier for the tower's firing delay (1.0 = no change)
     * @param damageBonus        the flat damage added to the tower's attacks (0 = no change)
     */
    public StatEvolution(String name, int cost, double rangeMultiplieur, double cadenceMultiplieur, int damageBonus){
        super(name, cost);
        this.rangeMultiplieur = rangeMultiplieur;
        this.cadenceMultiplieur = cadenceMultiplieur;
        this.damageBonus = damageBonus;
    }

    /**
     * Apply the stat multipliers and damage bonus to the specified tower.
     * * @param tower the tower to upgrade
     */
    public void apply(Tower tower){
        tower.setRange(tower.getRange() * this.rangeMultiplieur);
        tower.setCadence((int) (tower.getCadence() * this.cadenceMultiplieur));
        tower.setDamage(tower.getDamage() + this.damageBonus);

    }

    /**
     * Revert the stat multipliers and damage bonus on the specified tower,
     * restoring its previous statistics.
     * * @param tower the tower to downgrade
     */
    public void revert(Tower tower){
        tower.setRange(tower.getRange() / this.rangeMultiplieur);
        tower.setCadence((int) (tower.getCadence() / this.cadenceMultiplieur));
        tower.setDamage(tower.getDamage() - this.damageBonus);
    }



}
