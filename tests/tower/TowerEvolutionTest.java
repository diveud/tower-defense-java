package tower;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests des méthodes applyNextEvolution(), removeLastEvolution() et
 * getLastAppliedEvolution() de la classe Tower (via MonkeyTower).
 */
class TowerEvolutionTest {

    private MonkeyTower tower;

    @BeforeEach
    void setUp() {
        tower = new MonkeyTower(new Position(0, 0));
    }

    @Test
    void applyNextEvolutionReturnsTrueWhenAvailable() {
        assertTrue(tower.applyNextEvolution());
    }

    @Test
    void applyNextEvolutionReturnsFalseWhenNoneLeft() {
        // MonkeyTower has 3 evolutions; exhaust them all
        tower.applyNextEvolution();
        tower.applyNextEvolution();
        tower.applyNextEvolution();
        assertFalse(tower.applyNextEvolution());
    }

    @Test
    void applyNextEvolutionModifiesStats() {
        double rangeBefore = tower.getRange();
        tower.applyNextEvolution();
        // First evolution of MonkeyTower is a range boost
        assertNotEquals(rangeBefore, tower.getRange());
    }

    @Test
    void getLastAppliedEvolutionNullOnFreshTower() {
        assertNull(tower.getLastAppliedEvolution());
    }

    @Test
    void getLastAppliedEvolutionReturnsAppliedEvo() {
        tower.applyNextEvolution();
        assertNotNull(tower.getLastAppliedEvolution());
    }

    @Test
    void removeLastEvolutionReturnsFalseWhenNoneApplied() {
        assertFalse(tower.removeLastEvolution());
    }

    @Test
    void removeLastEvolutionReturnsTrueAfterApply() {
        tower.applyNextEvolution();
        assertTrue(tower.removeLastEvolution());
    }

    @Test
    void applyThenRemoveRestoresStats() {
        double rangeInitial   = tower.getRange();
        int    cadenceInitial = tower.getCadence();
        int    damageInitial  = tower.getDamage();

        tower.applyNextEvolution();
        tower.removeLastEvolution();

        assertEquals(rangeInitial,   tower.getRange(),   1e-9);
        assertEquals(cadenceInitial, tower.getCadence());
        assertEquals(damageInitial,  tower.getDamage());
    }

    @Test
    void multipleAppliesAccumulate() {
        double rangeAfterOne;
        tower.applyNextEvolution();
        rangeAfterOne = tower.getRange();

        // Apply the cadence evolution
        tower.applyNextEvolution();
        // Cadence should now be different from base
        assertNotEquals(new MonkeyTower(new Position(0,0)).getCadence(), tower.getCadence());
    }

    @Test
    void removeRestoresOnlyLastEvolution() {
        tower.applyNextEvolution(); // range evo
        double rangeAfterFirst = tower.getRange();
        tower.applyNextEvolution(); // cadence evo
        int cadenceAfterSecond = tower.getCadence();

        tower.removeLastEvolution(); // removes cadence evo
        // cadence should be back to base
        assertEquals(new MonkeyTower(new Position(0,0)).getCadence(), tower.getCadence());
        // range should still be boosted
        assertEquals(rangeAfterFirst, tower.getRange(), 1e-9);
    }

    @Test
    void getAvailableEvolutionsDecrementsOnApply() {
        int available = tower.getAvailableEvolutions().size();
        tower.applyNextEvolution();
        assertEquals(available - 1, tower.getAvailableEvolutions().size());
    }

    @Test
    void getAppliedEvolutionsIncrementsOnApply() {
        int applied = tower.getAppliedEvolutions().size();
        tower.applyNextEvolution();
        assertEquals(applied + 1, tower.getAppliedEvolutions().size());
    }
}
