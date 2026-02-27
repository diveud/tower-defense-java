package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class NeedleProjectileTest {
    @Test
    void testSpeed() {
        Balloon target = new L1RedBalloon(new Position(10, 0), 1);
        NeedleProjectile p = new NeedleProjectile(new Position(0, 0), target, 1);

        p.move(new ArrayList<>());
        assertEquals(2.5, p.x, 0.001, "L'aiguille doit avoir une vitesse de 2.5");
    }
}