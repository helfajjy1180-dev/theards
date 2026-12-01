package exercice2.com;

public class TestAlphabetRunnable {
	   public static void main(String[] args) {
	        AlphabetRunnable A1 = new AlphabetRunnable();
	        AlphabetRunnable A2 = new AlphabetRunnable();
	        AlphabetRunnable A3 = new AlphabetRunnable();
	        AlphabetRunnable A4 = new AlphabetRunnable();
	        Thread T1 = new Thread(A1, "Alpha1");
	        Thread T2 = new Thread(A2, "Alpha2");
	        Thread T3 = new Thread(A3, "Alpha3");
	        Thread T4 = new Thread(A4, "Alpha4");
	        T1.start();
	        T2.start();
	        T3.start();
	        T4.start();
	    }
}
