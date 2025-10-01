package State;

public class EstadoInscrito implements EstadoInscripcion {
    @Override
    public void aprobar(Inscripcion inscripcion) {
        System.out.println("La inscripción ya fue aprobada previamente");
    }

    @Override
    public void cancelar(Inscripcion inscripcion) {
        System.out.println("La inscripción ha sido cancelada");
        inscripcion.setEstado(new EstadoCancelado());
    }

    @Override
    public void ponerEnEspera(Inscripcion inscripcion) {
        System.out.println("La inscripción pasa de Inscrito a En Espera");
        inscripcion.setEstado(new EstadoEnEspera());
    }
}