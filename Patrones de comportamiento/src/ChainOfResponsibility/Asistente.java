package ChainOfResponsibility;

public class Asistente implements Handler {
    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public boolean handle(Solicitud solicitud) {
        // Si el nivel es 1, lo procesa y termina la cadena.
        if (solicitud.getNivelDificultad() == 1) {
            System.out.println("El Asistente resuelve la solicitud: " + solicitud.getDescripcion());
            return true; // ¡Solicitud manejada!
        }

        // Si no es nivel 1 y hay un siguiente eslabón, se lo pasa.
        if (next != null) {
            return next.handle(solicitud);
        }

        // No pudo manejarla y no hay siguiente.
        return false;
    }
}
