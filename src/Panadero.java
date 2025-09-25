public class Panadero implements Runnable {
    private String nombre;
    private int produccion;
    private Buffer buffer;

    public Panadero(String nombre,int produccion,Buffer buffer) {
        this.nombre = nombre;
        this.produccion=produccion;
        this.buffer=buffer;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getProduccion() {
        return produccion;
    }

    public void setProduccion(int produccion) {
        this.produccion = produccion;
    }

    @Override
    public void run() {
        for (int i = 0; i < produccion; i++) {
            try {
                buffer.ponerPan(nombre);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
