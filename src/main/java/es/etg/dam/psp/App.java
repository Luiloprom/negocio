package es.etg.dam.psp;

import java.util.ArrayList;
import java.util.List;

public class App {

    private static final String MSG_FINAL = "En total se han expuesto y vendido %d obras";

    private static final String MSG_HILOS = "Todos los hilos han terminado correctamente";
    private static final String MSG_ERROR_HILOS = "A ocurrido un error al esperar los hilos";

    private static final int NUM_OBRAS = 10;

    private static final String NOM_ALFARERO = "Juan";
    private static final String NOM_VENDEDOR = "David";

    public static void main(String[] args) {

        List<Thread> hilos = new ArrayList<>();

        Exposicion exposicion = new Exposicion();

        Thread alfarero = new Thread(new Alfarero(exposicion, NOM_ALFARERO, NUM_OBRAS));
        hilos.add(alfarero);
        alfarero.start();

        Thread vendedor = new Thread(new Vendedor(exposicion, NOM_VENDEDOR, NUM_OBRAS));
        hilos.add(vendedor);
        vendedor.start();

        String resultado = esperar(hilos);
        System.out.println(resultado);
        System.out.println(String.format(MSG_FINAL, NUM_OBRAS));
    }

    private static String esperar(List<Thread> hilos) {
        try {
            for (Thread hilo : hilos) {
                hilo.join();
            }
            return MSG_HILOS;
        } catch (InterruptedException e) {
            return MSG_ERROR_HILOS;
        }
    }
}