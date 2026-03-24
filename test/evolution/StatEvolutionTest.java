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

}
