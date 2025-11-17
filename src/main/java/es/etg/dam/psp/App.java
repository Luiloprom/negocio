package es.etg.dam.psp;

public class App {

    public static final int NUM_OBRAS = 10;
    public static void main(String[] args) {
        
        Exposicion exposicion = new Exposicion();

        for (int i = 0; i < NUM_OBRAS; i++) {
            Thread alfarero = new Thread(new Alfarero(exposicion));
            alfarero.start();
            Thread vendedor = new Thread(new Vendedor(exposicion));
            vendedor.start();
        }

       
    }
}