import java.util.*;
public class ApplicationConsole {
 private final Scanner scanner=new Scanner(System.in); 
 private final GestionCourses gestion=new GestionCourses();
 public ApplicationConsole(){}
 public static void main(String[] args){
        ApplicationConsole a=new ApplicationConsole();
        if(args.length>0&&args[0].equals("--auto"))a.modeAutomatique();
        else a.executer();
}
 private String lire(String message){
    System.out.print(message+" : ");
 return scanner.nextLine();
}
 private int entier(String message){
    while(true){
        try{
            return Integer.parseInt(lire(message));}
            catch(NumberFormatException e){
                System.out.println("Erreur : entier attendu");
        }
    }
}
 private double positif(String message){
    while(true){
        try{
            double d=Double.parseDouble(lire(message));
            if(Double.isFinite(d)&&d>0)return d;
        }catch(NumberFormatException e){}
        System.out.println("Erreur : nombre strictement positif attendu");
    }
}
 public void afficherMenu(){
    System.out.println("\nGESTION DE COURSES AUTOMOBILES\n1. Ajouter une voiture\n2. Afficher les voitures\n3. Rechercher une voiture\n4. Modifier une voiture\n5. Supprimer une voiture\n6. Creer et configurer une course\n7. Demarrer une course\n8. Consulter les resultats\n9. Consulter la course\n0. Quitter");
}
 public void executer(){
    while(true){
        afficherMenu();
        try{
            switch(entier("Votre choix")){
                case 0:return;
                case 1:ajouterVoiture();
                break;
                case 2:gestion.getVoitures().forEach(System.out::println);
                break;
                case 3:Voiture v=gestion.rechercherVoiture(entier("Identifiant"));
                System.out.println(v==null?"Voiture inexistante":v);
                break;
                case 4:gestion.modifierVoiture(entier("Identifiant"),lire("Nom"),lire("Marque"),positif("Vitesse"));
                break;
                case 5:gestion.supprimerVoiture(entier("Identifiant"));
                break;
                case 6:configurerCourse();
                break;
                case 7:demarrerCourse();
                break;
                case 8:afficherResultats();
                break;
                case 9:Course c=gestion.getCourse();
                if(c==null)throw new IllegalArgumentException("Aucune course");
                System.out.println(c);
                for(Participation p:c.getParticipants())
                    System.out.println(p.getIdVoiture()+" - "+p.getNomVoiture());
                break;
                default:System.out.println("Choix invalide");}
            }catch(IllegalArgumentException e){
                System.out.println("Erreur : "+e.getMessage());
            }
        }
    }
 public void ajouterVoiture(){
    gestion.ajouterVoiture(entier("Identifiant"),lire("Nom"),lire("Marque"),positif("Vitesse"));
    System.out.println("Ajout reussi");
}
 public void configurerCourse(){
    if(gestion.getVoitures().size()<2)throw new IllegalArgumentException("Deux voitures disponibles minimum");
    int id=entier("Identifiant course");
    String nom=lire("Nom course");
    double distance=positif("Distance");gestion.getVoitures().forEach(System.out::println);
    List<Integer> ids=new ArrayList<>();
    while(true){
        String s=lire("Identifiant participant (fin pour valider)");
        if(s.equalsIgnoreCase("fin")){
            
            if(ids.size()>=2)break;
            System.out.println("Deux participants minimum");continue;
        }try{
            int i=Integer.parseInt(s);
            if(gestion.rechercherVoiture(i)==null||ids.contains(i))System.out.println("Voiture inexistante ou deja inscrite");
            else ids.add(i);
        }catch(NumberFormatException e){
            System.out.println("Identifiant invalide");
        }
    }gestion.creerCourse(id,nom,distance,ids);
    System.out.println(gestion.getCourse());
    for(Participation p:gestion.getCourse().getParticipants())System.out.println(p.getIdVoiture()+" - "+p.getNomVoiture());
}
 public void demarrerCourse(){
    Course c=gestion.getCourse();if(c==null)throw new IllegalArgumentException("Aucune course");
    c.demarrer();afficherResultats();
}
 public void afficherResultats(){
    Course c=gestion.getCourse();
    if(c==null)throw new IllegalArgumentException("Aucun resultat disponible");
    List<Participation> ps=c.genererClassement();
    System.out.println("Gagnant : "+ps.get(0).getNomVoiture());
    int rang=0;
    for(Participation p:ps)System.out.println(++rang+". "+p.getNomVoiture()+" - "+p.getDistanceParcourue()+" km - "+p.getTourArrivee()+" tours");
    System.out.println("Total : "+c.getNombreTours()+" tours");
}
 public void modeAutomatique(){
    gestion.ajouterVoiture(1,"Ferrari","Ferrari",40);
    gestion.ajouterVoiture(2,"Porsche","Porsche",35);
    gestion.ajouterVoiture(3,"BMW","BMW",25);
    gestion.creerCourse(1,"Grand Prix",100,Arrays.asList(1,2,3));
    demarrerCourse();
}
}