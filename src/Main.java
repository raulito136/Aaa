public class Main {
    public static void main(String[] args) {
        Buffer buffer=new Buffer();
        Panadero panadero=new Panadero("Paco",5,buffer);
        Cliente cliente=new Cliente("Pepe",buffer);
        Thread paco=new Thread(panadero);
        Thread pepe=new Thread(cliente);
        paco.start();
        pepe.start();

    }
}