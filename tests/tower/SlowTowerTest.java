package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.Projectile;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

class SlowTowerTest {

    @Test
    void testAttributes() {
        SlowTower t = new SlowTower(new Position(0, 0));
        assertEquals(500, t.getCost());
    }

    @Test
    void testAction_SlowsBalloon() {
        SlowTower t = new SlowTower(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        assertFalse(target.isSlowed());

        Projectile p = t.action(target, 1);

        assertNull(p);
        assertTrue(target.isSlowed());
    }
}