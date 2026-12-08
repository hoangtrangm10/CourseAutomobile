import java.util.*;
public class GestionCourses {
 private final List<Voiture> voitures=new ArrayList<>(); 
 private Course course;
 public GestionCourses(){}
 public Voiture rechercherVoiture(int id){
    for(Voiture v:voitures)if(v.getId()==id)return v;
    return null;
}
 public void ajouterVoiture(int id,String nom,String marque,double vitesse){
    if(rechercherVoiture(id)!=null)throw new IllegalArgumentException("Identifiant en double");
    voitures.add(new Voiture(id,nom,marque,vitesse));
}
 public List<Voiture> getVoitures(){
    return Collections.unmodifiableList(voitures);
}
 private void verifierModifiable(int id){
    if(rechercherVoiture(id)==null)throw new IllegalArgumentException("Voiture inexistante");
    if(course!=null&&!course.estTerminee()&&course.contientVoiture(id))throw new IllegalArgumentException("Voiture inscrite a une course non terminee");
}
 public void modifierVoiture(int id,String nom,String marque,double vitesse){
    verifierModifiable(id);
    rechercherVoiture(id).modifier(nom,marque,vitesse);
}
 public void supprimerVoiture(int id){
    verifierModifiable(id);
    voitures.remove(rechercherVoiture(id));
}
 public void creerCourse(int id,String nom,double distance,List<Integer> ids){
    Course nouvelle=new Course(id,nom,distance);
    for(int i:ids){Voiture v=rechercherVoiture(i);
        if(v==null)throw new IllegalArgumentException("Voiture inexistante : "+i);nouvelle.inscrire(v);
    }
    if(!nouvelle.estValide())throw new IllegalArgumentException("Deux participants minimum");
    course=nouvelle;
}
 public Course getCourse(){
    return course;
}
}