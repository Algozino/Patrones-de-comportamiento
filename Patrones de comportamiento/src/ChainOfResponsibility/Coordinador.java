package ChainOfResponsibility;

public class Coordinador implements Handler {
    // Aunque es el último, es buena práctica tener la referencia por si la cadena crece.
    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public boolean handle(Solicitud solicitud) {
        // Corregido: >= en lugar de =>
        if (solicitud.getNivelDificultad() >= 3) {
            System.out.println("El Coordinador resuelve la solicitud: " + solicitud.getDescripcion());
            return true;
        }

        // Si hay un 'next' (aunque en nuestra configuración no lo habrá), se podría pasar.
        if (next != null) {
            return next.handle(solicitud);
        }

        // Si no cumple la condición y no hay 'next', la solicitud no se maneja.
        return false;
    }
}