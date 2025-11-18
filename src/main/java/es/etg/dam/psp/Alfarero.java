package es.etg.dam.psp;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Alfarero implements Runnable {
    private Exposicion exposicion;
    private String nombre;
    private int numObras;

    @Override
    public void run() {
        for (int i = 0; i <= numObras; i++) {
            try {
                exposicion.exponer(nombre, i);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
