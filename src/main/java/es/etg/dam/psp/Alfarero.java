package es.etg.dam.psp;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Alfarero implements Runnable {

    private final String MSG_ERROR = "El alfarero %s no a podido exponer la obra %d";

    private Exposicion exposicion;
    private String nombre;
    private int numObras;

    @Override
    public void run() {
        for (int i = 1; i <= numObras; i++) {
            try {
                exposicion.semaphore.acquire();
                exposicion.exponer(nombre, i);
                exposicion.semaphore.release();
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }
}
