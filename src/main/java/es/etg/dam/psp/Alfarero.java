package es.etg.dam.psp;

public class Alfarero implements Runnable{
    private Exposicion exposicion;
    
    public Alfarero(Exposicion exposicion){
        this.exposicion = exposicion;
    }

    @Override
    public void run(){
        while (true) { 
            try {                
                exposicion.exponer();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
