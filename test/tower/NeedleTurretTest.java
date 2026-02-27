package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.NeedleProjectile;
import projectile.Projectile;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

class NeedleTurretTest {

    @Test
    void testAttributes() {
        NeedleTurret t = new NeedleTurret(new Position(0, 0));
        assertEquals(350, t.getCost());
    }

    @Test
    void testAction() {
        NeedleTurret t = new NeedleTurret(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        Projectile p = t.action(target, 1);

        assertNotNull(p);
        assertTrue(p instanceof NeedleProjectile);
    }
}