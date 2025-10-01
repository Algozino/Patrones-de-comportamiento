package ChainOfResponsibility;

public class Profesor implements Handler {

    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public boolean handle(Solicitud solicitud) {
        if (solicitud.getNivelDificultad() == 2) {
            System.out.println("El Profesor resuelve la solicitud: " + solicitud.getDescripcion());
            return true;
        }

        if (next != null) {
            return next.handle(solicitud);
        }

        return false;
    }
}
