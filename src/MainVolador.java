public class MainVolador {
    //Hacemos el main
    public static void main(String[] args) {

        Volador[] voladores = {
                new Ave(),
                new Avion()
        };

        for (Volador volador : voladores) {

            volador.despegar();
            volador.volar();
            volador.aterrizar();

            System.out.println();
        }

        System.out.println(Volador.descripcion());

        System.out.println(
                "Altura máxima: " +
                        Volador.ALTURA_MAXIMA_METROS + " metros"
        );
    }
}
