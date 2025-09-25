public class Buffer {
    private boolean disponible;

    public synchronized void ponerPan(String nombre) throws InterruptedException {
        while (disponible)
            wait();
        disponible=true;
        notify();
        System.out.println("El panadero "+nombre+" ha producido un pan");
    }

    public synchronized void comprarPan(String nombre) throws InterruptedException {
        while(!disponible)
            wait();
        disponible=false;
        notify();
        System.out.println(nombre+" ha comprado un pan");
    }
}
