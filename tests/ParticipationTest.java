
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ParticipationTest {

    @Test
    void progression() {
        Voiture v = new Voiture(1, "Ferrari", "Ferrari", 40);
        Participation p = new Participation(v);
        p.initialiser();

        p.progresser(100, 1);
        assertEquals(50.0, p.getDistanceParcourue());

        p.progresser(100, 2);
        assertEquals(80.0, p.getDistanceParcourue());
    }

    @Test
    void detectionArrivee() {
        Voiture v = new Voiture(1, "Ferrari", "Ferrari", 40);
        Participation p = new Participation(v);
        p.initialiser();

        p.progresser(100, 1);
        assertFalse(p.estArrivee());

        p.progresser(100, 2);
        assertFalse(p.estArrivee());

        p.progresser(100, 3);
        assertTrue(p.estArrivee());

        assertEquals(100.0, p.getDistanceParcourue());
        assertEquals(3, p.getTourArrivee());
    }
}



