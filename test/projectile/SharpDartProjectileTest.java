package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class SharpDartProjectileTest {
    @Test
    void testSpeed() {
        Balloon target = new L1RedBalloon(new Position(10, 0), 1);
        SharpDartProjectile p = new SharpDartProjectile(new Position(0, 0), target, 2);

        p.move(new ArrayList<>());
        assertEquals(3.0, p.x, 0.001, "La fléchette pointue doit avoir une vitesse de 3.0");
    }
}