package evolution;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tower.BombTower;
import util.Position;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatEvolutionTest {

    private static final Position POS = new Position(0, 0);

    private BombTower tower;

    @BeforeEach
    void setUp() {
        tower = new BombTower(POS);
    }

    @Test
    void getNameReturnsNamePassedToConstructor() {
        StatEvolution evo = new StatEvolution("Boost", 200, 1.5, 2.0, 3);
        assertEquals("Boost", evo.getName());
    }

    @Test
    void getCostReturnsCostPassedToConstructor() {
        StatEvolution evo = new StatEvolution("Boost", 200, 1.5, 2.0, 3);
        assertEquals(200, evo.getCost());
    }

    // Apply
    @Test
    void applyMultipliesRange() {
        StatEvolution evo = new StatEvolution("RangeUp", 100, 2.0, 1.0, 0);
        evo.apply(tower);
        assertEquals(300.0, tower.getRange(), 1e-9);
    }

    @Test
    void applyMultipliesCadence() {
        StatEvolution evo = new StatEvolution("SpeedUp", 100, 1.0, 2.0, 0);
        evo.apply(tower);
        assertEquals(36, tower.getCadence());
    }

    @Test
    void applyAddsDamageBonus() {
        StatEvolution evo = new StatEvolution("DmgUp", 100, 1.0, 1.0, 10);
        evo.apply(tower);
        assertEquals(12, tower.getDamage());
    }

    @Test
    void applyAppliesAllStatsAtOnce() {
        StatEvolution evo = new StatEvolution("All", 300, 1.5, 2.0, 3);
        evo.apply(tower);
        assertEquals(225.0, tower.getRange());
        assertEquals(36, tower.getCadence());
        assertEquals(5, tower.getDamage());
    }

    // revert
    @Test
    void revertRestoresInitialRange() {
        StatEvolution evo = new StatEvolution("RangeUp", 100, 2.0, 1.0, 0);
        evo.apply(tower);
        evo.revert(tower);
        assertEquals(150.0, tower.getRange());
    }

    @Test
    void revertRestoresInitialCadence() {
        StatEvolution evo = new StatEvolution("SpeedUp", 100, 1.0, 2.0, 0);
        evo.apply(tower);
        evo.revert(tower);
        assertEquals(18, tower.getCadence());
    }

    @Test
    void revertRestoresInitialDamage() {
        StatEvolution evo = new StatEvolution("DmgUp", 100, 1.0, 1.0, 10);
        evo.apply(tower);
        evo.revert(tower);
        assertEquals(2, tower.getDamage());
    }

    @Test
    void revertRestoresAllStats() {
        StatEvolution evo = new StatEvolution("All", 300, 1.5, 2.0, 3);
        evo.apply(tower);
        evo.revert(tower);
        assertEquals(150.0, tower.getRange(),   1e-9);
        assertEquals(18,    tower.getCadence());
        assertEquals(2,     tower.getDamage());
    }

    @Test
    void applyThenRevertTwiceStatsUnchanged() {
        StatEvolution evo = new StatEvolution("Twice", 50, 2.0, 2.0, 5);
        evo.apply(tower);
        evo.revert(tower);
        evo.apply(tower);
        evo.revert(tower);
        assertEquals(150.0, tower.getRange());
        assertEquals(18,    tower.getCadence());
        assertEquals(2,     tower.getDamage());
    }
}
