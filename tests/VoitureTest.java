import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class VoitureTest {

    @Test
    void creationVoiture() {
        Voiture v = new Voiture(1, "Ferrari", "Ferrari", 40);

        assertEquals(1, v.getId());
        assertEquals("Ferrari", v.getNom());
        assertEquals("Ferrari", v.getMarque());
        assertEquals(40.0, v.getVitesse());
    }
}
