public class Cliente implements Runnable{
    private String nombre;
    private Buffer buffer;

    public Cliente(String nombre,Buffer buffer) {
        this.nombre = nombre;
        this.buffer=buffer;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                buffer.comprarPan(nombre);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
