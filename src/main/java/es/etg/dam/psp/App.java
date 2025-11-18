package es.etg.dam.psp;

public class App {

    private static final int NUM_OBRAS = 10;

    public static void main(String[] args) {

        Exposicion exposicion = new Exposicion();

        Thread alfarero = new Thread(new Alfarero(exposicion, "Juan", NUM_OBRAS));
        alfarero.start();

        Thread vendedor = new Thread(new Vendedor(exposicion, "David", NUM_OBRAS));
        vendedor.start();
    }
}