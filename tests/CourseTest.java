import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

class CourseTest {

    @Test
    void coherenceClassement() {
        Course course = new Course(1, "Course1", 100);

        Voiture v1 = new Voiture(1, "BMW", "BMW", 20);
        Voiture v2 = new Voiture(2, "Audi", "Audi", 30);
        Voiture v3 = new Voiture(3, "Ferrari", "Ferrari", 40);

        course.inscrire(v1);
        course.inscrire(v2);
        course.inscrire(v3);

        course.demarrer();

        List<Participation> classement = course.genererClassement();

        assertEquals(3, classement.size());
        assertEquals(3, classement.get(0).getIdVoiture());
        assertEquals(2, classement.get(1).getIdVoiture());
        assertEquals(1, classement.get(2).getIdVoiture());
    }
}
