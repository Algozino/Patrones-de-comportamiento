package State;

public class EstadoEnEspera implements EstadoInscripcion {
    @Override
    public void aprobar(Inscripcion inscripcion) {
        System.out.println("Aprobado, La inscripción pasa de En Espera a Inscrito");
        inscripcion.setEstado(new EstadoInscrito());
    }

    @Override
    public void cancelar(Inscripcion inscripcion) {
        System.out.println("La inscripción en espera ha sido cancelada");
        inscripcion.setEstado(new EstadoCancelado());
    }

    @Override
    public void ponerEnEspera(Inscripcion inscripcion) {
        System.out.println("La inscripción ya se encuentra en la lista de espera");
    }
}
