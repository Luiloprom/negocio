package es.etg.dam.psp;

public class App {

    private static final int NUM_OBRAS = 10;

    private static final String NOM_ALFARERO = "Juan";
    private static final String NOM_VENDEDOR = "David";

    public static void main(String[] args) {

        Exposicion exposicion = new Exposicion();

        Thread alfarero = new Thread(new Alfarero(exposicion, NOM_ALFARERO, NUM_OBRAS));
        alfarero.start();

        Thread vendedor = new Thread(new Vendedor(exposicion, NOM_VENDEDOR, NUM_OBRAS));
        vendedor.start();
    }
}