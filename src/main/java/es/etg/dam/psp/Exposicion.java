package es.etg.dam.psp;

public class Exposicion {
    private final String MSG_EXPONER = "El alfarero %s a expuesto la obra %d";
    private final String MSG_VENDER = "El vendedor %s a vendido una obra %d";
    private final int MAX_OBRAS = 1;
    private final int MIN_OBRAS = 0;

    private int numObras = 0;

    public synchronized void exponer(String nombre, int numObra) throws InterruptedException {
        if (numObras == MAX_OBRAS) {
            wait();
        } else {
            numObras++;
            notify();
            System.out.println(String.format(MSG_EXPONER, nombre, numObra));
        }
    }

    public synchronized void vender(String nombre, int numObra) throws InterruptedException {
        if (numObras == MIN_OBRAS) {
            wait();
        } else {
            numObras--;
            notify();
            System.out.println(String.format(MSG_VENDER, nombre, numObra));
        }
    }

}
