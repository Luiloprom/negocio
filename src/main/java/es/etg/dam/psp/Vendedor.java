package es.etg.dam.psp;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Vendedor implements Runnable {
    private final String MSG_ERROR = "El vendedor $s no a podido vender la obra $d";

    private Exposicion exposicion;
    private String nombre;
    private int numObras;

    @Override
    public void run() {
        for (int i = 0; i <= numObras; i++) {
            try {
                exposicion.vender(nombre, i);
            } catch (InterruptedException e) {
                System.out.println(String.format(MSG_ERROR, nombre, i));
            }
        }
    }

}
