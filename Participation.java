public class Participation {
private final int idVoiture;
private final String nomVoiture; 
private final double vitesse; 
private double distanceParcourue; 
private int tourArrivee;
 public Participation(Voiture voiture){
    idVoiture=voiture.getId();
    nomVoiture=voiture.getNom();
    vitesse=voiture.getVitesse();
}
 void initialiser(){
    distanceParcourue=0;tourArrivee=0;
}
 void progresser(double distanceTotale,int tour){
    if(!estArrivee()){
        distanceParcourue=Math.min(distanceTotale,vitesse*tour);
        if(distanceParcourue>=distanceTotale)tourArrivee=tour;
    }
}
 public boolean estArrivee(){
    return tourArrivee>0;
} public int getIdVoiture(){
    return idVoiture;
} public String getNomVoiture(){
    return nomVoiture;
} public double getDistanceParcourue(){
    return distanceParcourue;
} public int getTourArrivee(){
    return tourArrivee;
} public double calculerTempsTheorique(double distanceTotale){
    return distanceTotale/vitesse;
}
}
