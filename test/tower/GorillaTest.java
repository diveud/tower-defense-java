package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.Projectile;
import projectile.SharpDartProjectile;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

class GorillaTest {

    @Test
    void testAttributes() {
        Gorilla g = new Gorilla(new Position(0, 0));
        assertEquals(1200, g.getCost());
    }

    @Test
    void testAction() {
        Gorilla g = new Gorilla(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        Projectile p = g.action(target, 1);

        assertNotNull(p);
        assertTrue(p instanceof SharpDartProjectile);
    }
}