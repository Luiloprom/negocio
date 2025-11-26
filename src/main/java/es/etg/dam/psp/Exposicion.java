package es.etg.dam.psp;

public class Exposicion {
    private final String MSG_EXPONER = "El alfarero %s a expuesto la obra %d";
    private final String MSG_VENDER = "El vendedor %s a vendido una obra %d \n";
    private final int MAX_OBRAS = 1;
    private final int MIN_OBRAS = 0;

    private int numObras = 0;

    public synchronized void exponer(String nombre, int numObra) throws InterruptedException {
        while (numObras == MAX_OBRAS) {
            wait();
        }
        numObras++;
        System.out.println(String.format(MSG_EXPONER, nombre, numObra));
        notify();
    }

    public synchronized void vender(String nombre, int numObra) throws InterruptedException {
        while (numObras == MIN_OBRAS) {
            wait();
        }
        numObras--;
        System.out.println(String.format(MSG_VENDER, nombre, numObra));
        notify();
    }

}
