package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class BombProjectileTest {
    @Test
    void testSpeedAndType() {
        Balloon target = new L1RedBalloon(new Position(10, 0), 1);
        BombProjectile p = new BombProjectile(new Position(0, 0), target, 2);

        assertTrue(p instanceof AOEProjectile, "La bombe doit être un projectile de zone");

        p.move(new ArrayList<>());
        assertEquals(1.5, p.x, 0.001, "La bombe doit avoir une vitesse de 1.5");
    }
}