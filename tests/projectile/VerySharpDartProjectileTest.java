package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class VerySharpDartProjectileTest {
    @Test
    void testSpeed() {
        Balloon target = new L1RedBalloon(new Position(100, 0), 1);
        VerySharpDartProjectile p = new VerySharpDartProjectile(new Position(0, 0), target, 4);

        p.move(new ArrayList<>());
        assertEquals(6.0, p.x, 0.001, "La fléchette sniper doit avoir une vitesse de 6.0");
    }
}