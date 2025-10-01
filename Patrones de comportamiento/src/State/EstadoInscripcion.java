package State;

public interface EstadoInscripcion {
    void aprobar(Inscripcion inscripcion);
    void cancelar(Inscripcion inscripcion);
    void ponerEnEspera(Inscripcion inscripcion);
}
