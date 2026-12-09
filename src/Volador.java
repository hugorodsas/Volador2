public interface Volador {
    //Creamos una variable que no va a cambiar
    int ALTURA_MAXIMA_METROS = 12000;
    //Hacemos lo metodos que nos piden
    //volar, aterrizar, despegar, anunciar y su descripcion
    //cada uno con su propio mensaje
    void volar();

    default void aterrizar() {
        System.out.println("El objeto está aterrizando.");
    }

    default void despegar() {
        anunciar("El objeto está despegando.");
    }

    private void anunciar(String mensaje) {
        System.out.println("[AVISO] " + mensaje);
    }

    static String descripcion() {
        return "Un volador es un ser u objeto que puede mantenerse en el aire.";
    }
}
