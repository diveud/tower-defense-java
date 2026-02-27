package projectile;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileTest {

    private static class MockProjectile extends Projectile {
        public MockProjectile(Position startPos, Balloon target, int damage, double speed) {
            super(startPos, target, damage, speed);
        }
        @Override
        protected void hit(List<Balloon> balloons) {
        }
    }

    private Projectile projectile;
    private Balloon target;

    @BeforeEach
    void setUp() {
        target = new L1RedBalloon(new Position(10, 0), 1);
        projectile = new MockProjectile(new Position(0, 0), target, 1, 2.0);
    }

    @Test
    void testMove_AdvancesTowardsTarget() {
        projectile.move(new ArrayList<>());

        assertEquals(2.0, projectile.x, 0.001, "Le projectile doit avancer de sa vitesse");
        assertEquals(0.0, projectile.y, 0.001);
    }

    @Test
    void testMove_HitDetection() {
        projectile = new MockProjectile(new Position(9, 0), target, 1, 2.0);

        assertFalse(projectile.hasHit(), "Ne doit pas avoir touché avant le move");

        projectile.move(new ArrayList<>());

        assertTrue(projectile.hasHit(), "Doit détecter la collision si dist <= speed");
        assertEquals(10.0, projectile.x, 0.001, "Doit se 'coller' à la position exacte de la cible");
    }
}