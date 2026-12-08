import java.util.*;
public class Course {
    private final int id;
    private final String nom;
    private final double distanceTotale;
    private int nombreTours;
    private boolean terminee;
    private final List<Participation> participants=new ArrayList<>();
    public Course(int id,String nom,double distance){
        if(!Double.isFinite(distance)||distance<=0)throw new IllegalArgumentException("Distance invalide");
        this.id=id;this.nom=nom;distanceTotale=distance;
    }
void inscrire(Voiture voiture){
    if(terminee||contientVoiture(voiture.getId()))throw new IllegalArgumentException("Inscription impossible ou doublon");
    participants.add(new Participation(voiture));
}
public boolean contientVoiture(int id){
    return participants.stream().anyMatch(p->p.getIdVoiture()==id);
}
public boolean estValide(){
    return participants.size()>=2;
}
public boolean estTerminee(){
    return terminee;
}
public int getNombreTours(){
    return nombreTours;
}
public double getDistanceTotale(){
    return distanceTotale;
}
public List<Participation> getParticipants(){
    return Collections.unmodifiableList(participants);
}
public void demarrer(){
    if(!estValide()||terminee)throw new IllegalArgumentException("Course invalide ou deja terminee");
    for(Participation p:participants){
        if(p.calculerTempsTheorique(distanceTotale)>Integer.MAX_VALUE)throw new IllegalArgumentException("Nombre de tours trop grand");p.initialiser();
    }
    nombreTours=0;
    while(participants.stream().anyMatch(p->!p.estArrivee())){
        nombreTours++;System.out.println("Tour "+nombreTours);
        for(Participation p:participants){
            if(!p.estArrivee())p.progresser(distanceTotale,nombreTours);
            System.out.println(p.getNomVoiture()+" : "+p.getDistanceParcourue()+" km");
        }
    }
    terminee=true;
}
 public List<Participation> genererClassement(){
    if(!terminee)throw new IllegalArgumentException("Aucun resultat disponible");
    List<Participation> classement=new ArrayList<>(participants);
    
    classement.sort(Comparator.comparingInt(Participation::getTourArrivee).thenComparingDouble(p->p.calculerTempsTheorique(distanceTotale)).thenComparingInt(Participation::getIdVoiture));return classement;
}
 public String toString(){
    return id+" - "+nom+" - "+distanceTotale+" km - "+participants.size()+" participants";

}
}
