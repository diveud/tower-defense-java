package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.Projectile;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

class IceTowerTest {

    @Test
    void testAttributes() {
        IceTower t = new IceTower(new Position(0, 0));
        assertEquals(400, t.getCost());
    }

    @Test
    void testAction_FreezesBalloon() {
        IceTower t = new IceTower(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        assertFalse(target.isFrozen());

        Projectile p = t.action(target, 1);

        assertNull(p);
        assertTrue(target.isFrozen());
    }

    @Test
    void testAction_AlreadyFrozen() {
        IceTower t = new IceTower(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);
        target.freeze(5); // Déjà gelé

        Projectile p = t.action(target, 1);

        assertNull(p);
        assertTrue(target.isFrozen());
    }
}