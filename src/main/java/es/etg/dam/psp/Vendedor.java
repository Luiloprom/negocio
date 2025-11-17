package es.etg.dam.psp;

public class Vendedor implements Runnable{
    private Exposicion exposicion;

    public Vendedor(Exposicion exposicion){
        this.exposicion = exposicion;
    }

    @Override
    public void run(){
        while (true) { 
            try {
                Thread.sleep(500);
                exposicion.vender();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}
