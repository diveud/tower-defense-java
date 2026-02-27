package tower;

import balloon.Balloon;
import balloon.L1RedBalloon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import projectile.Projectile;
import util.Position;

import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class TowerTest {

    private Tower tower;
    private List<Balloon> balloons;

    @BeforeEach
    void setUp() {
        // On utilise MonkeyTower pour tester la logique abstraite de Tower
        tower = new MonkeyTower(new Position(0, 0));
        balloons = new ArrayList<>();
    }

    @Test
    void testGetPos() {
        assertEquals(new Position(0, 0), tower.getPos());
    }

    @Test
    void testGetCost() {
        assertEquals(200, tower.getCost());
    }

    @Test
    void testDistanceTo() {
        Balloon b = new L1RedBalloon(new Position(3, 4), 1);
        assertEquals(5.0, tower.distanceTo(b), 0.001);
    }

    @Test
    void testGetBalloonsInRange() {
        // Portée du singe = 100
        Balloon b1 = new L1RedBalloon(new Position(50, 0), 1);
        Balloon b2 = new L1RedBalloon(new Position(150, 0), 1);
        balloons.add(b1);
        balloons.add(b2);

        List<Balloon> inRange = tower.getBalloonsInRange(balloons);

        assertEquals(1, inRange.size());
        assertTrue(inRange.contains(b1));
        assertFalse(inRange.contains(b2));
    }

    @Test
    void testGetMostAdvanced() {
        Balloon b1 = new L1RedBalloon(new Position(0, 0), 1);
        Balloon b2 = new L1RedBalloon(new Position(0, 0), 1);

        // On simule l'avancement via réflexion pour modifier pathIndex (protected)
        setPathIndex(b1, 5);
        setPathIndex(b2, 10); // b2 est plus avancé

        balloons.add(b1);
        balloons.add(b2);

        Balloon result = tower.getMostAdvanced(balloons);
        assertEquals(b2, result, "Doit retourner le ballon avec le plus grand pathIndex");
    }

    @Test
    void testTick_FireWhenReady() {
        Balloon b = new L1RedBalloon(new Position(10, 10), 1);
        balloons.add(b);

        // Au début, cooldown = 0, la tour doit tirer
        Projectile p = tower.tick(balloons, 1);
        assertNotNull(p, "La tour doit tirer si un ennemi est à portée et cooldown à 0");
    }

    @Test
    void testTick_CooldownLogic() {
        Balloon b = new L1RedBalloon(new Position(10, 10), 1);
        balloons.add(b);

        // 1er tir
        tower.tick(balloons, 1);

        Projectile p = tower.tick(balloons, 2);
        assertNull(p, "La tour ne doit pas tirer pendant le cooldown");
    }

    @Test
    void testTick_DecrementCooldown() {
        Balloon b = new L1RedBalloon(new Position(10, 10), 1);
        balloons.add(b);

        tower.tick(balloons, 1); // Tir -> Cooldown mis à 10

        for(int i=0; i<10; i++) {
            assertNull(tower.tick(balloons, i));
        }

        assertNotNull(tower.tick(balloons, 20));
    }

    // Méthode utilitaire pour modifier le pathIndex protected
    private void setPathIndex(Balloon b, int index) {
        try {
            Field f = Balloon.class.getDeclaredField("pathIndex");
            f.setAccessible(true);
            f.setInt(b, index);
        } catch (Exception e) {
            fail("Erreur reflection: " + e.getMessage());
        }
    }
}