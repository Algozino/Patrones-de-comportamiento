package State;

public class EstadoCancelado implements EstadoInscripcion {
    @Override
    public void aprobar(Inscripcion inscripcion) {
        System.out.println("No se puede aprobar una inscripción cancelada.");
    }

    @Override
    public void cancelar(Inscripcion inscripcion) {
        System.out.println("La inscripción ya está cancelada.");
    }

    @Override
    public void ponerEnEspera(Inscripcion inscripcion) {
        System.out.println("No se puede poner en espera una inscripción cancelada.");
    }
}
