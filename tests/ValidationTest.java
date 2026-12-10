import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ValidationTest {

    @Test
    void vitesseInvalide() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Voiture(1, "Ferrari", "Ferrari", -40);
        });
    }
}
