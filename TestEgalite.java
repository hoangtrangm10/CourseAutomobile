import java.util.*;
public class TestEgalite {
 public static void main(String[] args) throws InterruptedException {
  for(int i=1;i<=5;i++) {
   GestionCourses g=new GestionCourses();g.ajouterVoiture(2,"BMW","BMW",50);g.ajouterVoiture(1,"Ferrari","Ferrari",50);g.creerCourse(1,"Test",100,Arrays.asList(2,1));
   new CourseConcurrente(g.getCourse()).demarrerThreads();
   System.out.println("Essai "+i+" : "+g.getCourse().genererClassement().get(0).getIdVoiture());
  }
 }
}
