import java.util.*;
import java.util.concurrent.*;
public class CourseConcurrente {
    private final Course course;
    private final ClassementPartage classement = new ClassementPartage();
    public CourseConcurrente(Course course) { this.course = course; }
    private List<VoitureRunnable> preparer() {
        if (course == null || !course.estValide() || course.estTerminee())
            throw new IllegalArgumentException("Course invalide ou deja terminee");
        List<VoitureRunnable> taches = new ArrayList<>();
        for (Participation p : course.getParticipants()) {
            if (p.calculerTempsTheorique(course.getDistanceTotale()) > Integer.MAX_VALUE)
                throw new IllegalArgumentException("Nombre de tours trop grand");
            p.initialiser();
            taches.add(new VoitureRunnable(p, course.getDistanceTotale(), classement));
        }
        return taches;
    }
    public void demarrerThreads() throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (VoitureRunnable tache : preparer()) threads.add(new Thread(tache));
        for (Thread t : threads) t.start();
        try {
            for (Thread t : threads) t.join();
        } catch (InterruptedException e) {
            for (Thread t : threads) t.interrupt();
            for (Thread t : threads) {
                while (t.isAlive()) {
                    try { t.join(); } catch (InterruptedException ignored) { }
                }
            }
            Thread.currentThread().interrupt();
            throw e;
        }
        terminer();
    }
    public void demarrerPool() throws InterruptedException {
        List<VoitureRunnable> taches = preparer();
        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<?>> futures = new ArrayList<>();
        try {
            for (VoitureRunnable tache : taches) futures.add(pool.submit(tache));
            pool.shutdown();
            for (Future<?> f : futures) f.get();
            terminer();
        } catch (ExecutionException e) {
            throw new IllegalStateException("Echec d'une tache", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        } finally {
            pool.shutdownNow();
            boolean interrompu = Thread.interrupted();
            while (!pool.isTerminated()) {
                try { pool.awaitTermination(1, TimeUnit.SECONDS); }
                catch (InterruptedException e) { interrompu = true; }
            }
            if (interrompu) Thread.currentThread().interrupt();
        }
    }
    private void terminer() {
        course.terminerConcurrente(classement.getClassement());
    }
}
