package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import projectile.BombProjectile;
import projectile.ExtraBombProjectile;
import projectile.Projectile;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

class BombTowerTest {

    @Test
    void testAttributes() {
        BombTower b = new BombTower(new Position(0, 0));
        assertEquals(600, b.getCost());
    }

    @Test
    void testAction() {
        BombTower b = new BombTower(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        Projectile p = b.action(target, 1);

        assertNotNull(p);
        assertTrue(p instanceof BombProjectile);
    }

    @Test
    void testExtraBomb() {
        BombTower b = new BombTower(new Position(0, 0));
        Balloon target = new L1RedBalloon(new Position(10, 10), 1);

        b.setHasExtraBomb(true);
        Projectile p = b.action(target, 1);

        assertNotNull(p);
        assertTrue(p instanceof ExtraBombProjectile);

        b.setHasExtraBomb(false);
        p = b.action(target, 1);
        assertTrue(p instanceof BombProjectile);
    }
}