public class TestReferencias {
    //Creamos los metodos que nos piden

    public static void modificar(Caja c) {
        c.setContenido("contenido modificado");
    }

    public static void reasignar(Caja c) {
        c = new Caja("nueva");
    }

    public static void incrementar(int n) {
        n = n + 10;
    }

    public static void main(String[] args) {
        //Hacemos el main

        Caja caja = new Caja("original");
        int numero = 5;

        modificar(caja);
        System.out.println("Después de modificar: " + caja.getContenido());

        reasignar(caja);
        System.out.println("Después de reasignar: " + caja.getContenido());

        incrementar(numero);
        System.out.println("Después de incrementar: " + numero);

        Caja a = new Caja("libros");
        Caja b = a;

        b.setContenido("cuadernos");
        System.out.println("Contenido de a: " + a.getContenido());

        Caja c = null;

        try {
            System.out.println(c.getContenido());
        } catch (NullPointerException e) {
            System.out.println("No se puede utilizar una referencia null.");
        }
    }
}
