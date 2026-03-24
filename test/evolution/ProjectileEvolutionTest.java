package evolution;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tower.BombTower;
import util.Position;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProjectileEvolutionTest {
    private static final Position POS = new Position(0, 0);

    private BombTower tower;

    @BeforeEach
    void setUp() {
        tower = new BombTower(POS);
    }

    @Test
    void getNameReturnsName() {
        ProjectileEvolution evo = new ProjectileEvolution("ExtraBomb", 150);
        assertEquals("ExtraBomb", evo.getName());
    }

    @Test
    void getCostReturnsCost() {
        ProjectileEvolution evo = new ProjectileEvolution("ExtraBomb", 150);
        assertEquals(150, evo.getCost());

    }
}
