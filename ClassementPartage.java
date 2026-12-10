import java.util.*;
public class ClassementPartage {
    private final List<Participation> arrivees = new ArrayList<>();
    public synchronized void enregistrer(Participation p) {
        if (!p.estArrivee()) throw new IllegalArgumentException("Voiture non arrivee");
        for (Participation a : arrivees)
            if (a.getIdVoiture() == p.getIdVoiture()) return;
        arrivees.add(p);
        System.out.println(p.getNomVoiture() + " franchit la ligne d'arrivee !");
    }
    public synchronized List<Participation> getClassement() {
        return new ArrayList<>(arrivees);
    }
}
