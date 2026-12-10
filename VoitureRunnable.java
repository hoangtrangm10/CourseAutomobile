public class VoitureRunnable implements Runnable {
    private final Participation p;
    private final double distance;
    private final ClassementPartage classement;
    public VoitureRunnable(Participation p, double distance, ClassementPartage classement) {
        this.p = p; this.distance = distance; this.classement = classement;
    }
    @Override public void run() {
        int tour = 0;
        try {
            while (!p.estArrivee() && !Thread.currentThread().isInterrupted()) {
                p.progresser(distance, ++tour);
                if (p.estArrivee()) classement.enregistrer(p);
                System.out.println("[" + p.getNomVoiture() + "] " + p.getDistanceParcourue() + " / " + distance + " km");
                if (!p.estArrivee()) Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
