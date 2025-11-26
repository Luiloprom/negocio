package es.etg.dam.psp;

import java.util.concurrent.Semaphore;

public class Exposicion {

    public Semaphore semaphore = new Semaphore(1, true);

    private final String MSG_EXPONER = "El alfarero %s a expuesto la obra %d";
    private final String MSG_VENDER = "El vendedor %s a vendido una obra %d \n";

    private int numObras = 0;

    public void exponer(String nombre, int numObra) throws InterruptedException {
        while (numObra == 0) {
            numObras++;
            System.out.println(String.format(MSG_EXPONER, nombre, numObra));
        }

    }

    public void vender(String nombre, int numObra) throws InterruptedException {
        while (numObra == 1) {
            numObras--;
            System.out.println(String.format(MSG_VENDER, nombre, numObra));
        }
    }

}
