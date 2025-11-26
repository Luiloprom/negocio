package es.etg.dam.psp;

import java.util.concurrent.Semaphore;

public class Exposicion {

    private final Semaphore exponer = new Semaphore(1);
    private final Semaphore vender = new Semaphore(0);

    private final String MSG_EXPONER = "El alfarero %s a expuesto la obra %d";
    private final String MSG_VENDER = "El vendedor %s a vendido una obra %d \n";

    public void exponer(String nombre, int numObra) throws InterruptedException {
        exponer.acquire();
        System.out.println(String.format(MSG_EXPONER, nombre, numObra));
        vender.release();
    }

    public void vender(String nombre, int numObra) throws InterruptedException {
        vender.acquire();
        System.out.println(String.format(MSG_VENDER, nombre, numObra));
        exponer.release();
    }

}
