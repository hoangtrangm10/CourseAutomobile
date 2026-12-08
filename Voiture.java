public class Voiture {
 private final int id; private String nom, marque; private double vitesse;
 public Voiture(int id,String nom,String marque,double vitesse){this.id=id; modifier(nom,marque,vitesse);}
 public int getId(){return id;} public String getNom(){return nom;} public String getMarque(){return marque;} public double getVitesse(){return vitesse;}
 void modifier(String nom,String marque,double vitesse){if(!Double.isFinite(vitesse)||vitesse<=0) throw new IllegalArgumentException("Vitesse invalide"); this.nom=nom;this.marque=marque;this.vitesse=vitesse;}
 public String toString(){return id+" - "+nom+" - "+marque+" - "+vitesse+" km/tour";}
}
