package tp.threads.basic;


public class TwoThread extends Thread {

    // Partie A, B, C, D et E : méthode run()
    @Override
    public void run() {

        // Partie A et B
        for (int i = 0; i < 10; i++) {

            System.out.println(
                Thread.currentThread().getName() + " thread"
            );

            // Partie C : yield()
            // Thread.yield();

            // Partie D : sleep()
            // waitMs(200);
        }
    }

    // Partie D : méthode pause
    static void waitMs(long m) {

        System.out.println("Pause de " + m + " ms");

        try {
            Thread.sleep(m);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Extension : délais aléatoires
    public static void runAleatoire() {

        try {

            long startDelay = (long) (Math.random() * 1000);

            Thread.sleep(startDelay);

            for (int i = 1; i <= 10; i++) {

                System.out.println(
                    Thread.currentThread().getName() + " : " + i
                );

                long pause = (long) (Math.random() * 5000);

                Thread.sleep(pause);
            }

            System.out.println("*** " +
                Thread.currentThread().getName() +
                " a fini de compter jusqu'à 10");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {

        // Partie A, B, C et D
        TwoThread tt = new TwoThread();

        tt.setName("Worker");

        Thread.currentThread().setName("Main");

        tt.start();

        for (int i = 0; i < 10; i++) {

            System.out.println(
                Thread.currentThread().getName() + " thread"
            );

            // Partie C
            // Thread.yield();

            // Partie D
            // waitMs(200);
        }

        // Partie E : création de plusieurs threads
        int n = 3;

        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Paramètre invalide, n=3 par défaut.");
            }
        }

        if (n < 1) n = 1;
        if (n > 10) n = 10;

        TwoThread[] threads = new TwoThread[n];

        for (int i = 0; i < n; i++) {

            threads[i] = new TwoThread();

            threads[i].setName("Thread " + (i + 1));

            threads[i].start();
        }

        // Attendre la fin des threads
        for (int i = 0; i < n; i++) {

            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("Tous les threads ont terminé.");
    }
}
