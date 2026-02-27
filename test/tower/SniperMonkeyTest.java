package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.Projectile;
import projectile.VerySharpDartProjectile;
import util.Position;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SniperMonkeyTest {

    @Test
    void testAttributes() {
        SniperMonkey s = new SniperMonkey(new Position(0, 0));
        assertEquals(500, s.getCost());
    }

    @Test
    void testInfiniteRange() {
        SniperMonkey s = new SniperMonkey(new Position(0, 0));
        Balloon farBalloon = new L1RedBalloon(new Position(10000, 10000), 1);

        List<Balloon> result = s.getBalloonsInRange(Collections.singletonList(farBalloon));

        assertEquals(1, result.size());
        assertEquals(farBalloon, result.get(0));
    }

    @Test
    void testAction() {
        SniperMonkey s = new SniperMonkey(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        Projectile p = s.action(target, 1);

        assertNotNull(p);
        assertTrue(p instanceof VerySharpDartProjectile);
    }
}