package exercice5;


public class TestGare {

    public static void main(String[] args) {

        Gare gare = new Gare();

        // Créer 5 passagers
        for (int i = 1; i <= 5; i++) {

            Thread t = new Thread(
                new Passager("Passager-" + i, gare)
            );

            t.start();
        }

        // Créer un train avec 3 places
        Train train = new Train(gare, 3, 3000, 2000);

        train.start();
    }
}
