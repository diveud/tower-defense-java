package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AOEProjectileTest {

    private static class MockAOEProjectile extends AOEProjectile {
        public MockAOEProjectile(Position startPos, Balloon target) {
            super(startPos, target, 10, 1.0, 1.5, "TestBomb");
        }
    }

    @Test
    void testHit_BlastRadius() {
        Balloon target = new L1RedBalloon(new Position(10, 10), 100);

        Balloon bClose = new L1RedBalloon(new Position(11, 10), 100);

        Balloon bFar = new L1RedBalloon(new Position(12, 10), 100);

        List<Balloon> balloons = new ArrayList<>();
        balloons.add(target);
        balloons.add(bClose);
        balloons.add(bFar);

        MockAOEProjectile p = new MockAOEProjectile(new Position(10, 10), target);

        p.hit(balloons);

        assertTrue(target.getHp() < 100, "La cible principale doit prendre des dégâts");
        assertTrue(bClose.getHp() < 100, "Le ballon proche doit prendre des dégâts de zone");
        assertEquals(1, bFar.getHp(), "Le ballon loin doit rester intact (HP max du L1 = 1)");
    }
}