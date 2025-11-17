package es.etg.dam.psp;

public class Exposicion {
    private int numObras = 0;

    public synchronized void exponer() throws InterruptedException{
        if (numObras == 0){
            System.out.println("El alfarero va a exponer");
            numObras++;
            System.out.println("La obra ya esta expuesta");
            notify();
        }
    }

    public synchronized void vender() throws InterruptedException{
        wait();
        System.out.println("El vendedor va a vender una obra");
        numObras--;
        System.out.println("El vendedor ya a vendido la obra");
        notify();
    }

}
