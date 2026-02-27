package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class DartProjectileTest {
    @Test
    void testAttributesAndDirectHit() {
        Balloon target = new L1RedBalloon(new Position(10, 0), 5);
        DartProjectile p = new DartProjectile(new Position(0, 0), target, 1);

        p.move(new ArrayList<>());
        assertEquals(2.0, p.x, 0.001, "La fléchette doit avoir une vitesse de 2.0");

        p = new DartProjectile(new Position(10, 0), target, 1);
        p.hit(new ArrayList<>());

        assertEquals(0, target.getHp(), "La cible doit avoir perdu 1 PV (1 - 1 = 0)");
    }
}