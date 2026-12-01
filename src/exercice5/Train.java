package exercice5;


public class Train extends Thread {

    private final Gare gare;
    private final long delaiArrivee;
    private final long delaiStation;
    private final int places;

    public Train(Gare gare, int places,
                 long arriveeMs, long stationMs) {

        this.gare = gare;
        this.places = places;
        this.delaiArrivee = arriveeMs;
        this.delaiStation = stationMs;
    }

    @Override
    public void run() {

        try {
            // Attendre avant l'arrivée
            Thread.sleep(delaiArrivee);

            // Annoncer l'arrivée
            gare.arriveeTrain(places);

            // Rester à la gare
            Thread.sleep(delaiStation);

            // Annoncer le départ
            gare.departTrain();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
