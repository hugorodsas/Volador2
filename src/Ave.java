//Clase que implementa Volador y sobreescribe el metodo de volar
public class Ave implements Volador {

    @Override
    public void volar() {
        System.out.println("El ave vuela batiendo sus alas.");
    }
}
