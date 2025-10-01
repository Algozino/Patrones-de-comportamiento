package State;

public class Inscripcion {
    private EstadoInscripcion estadoActual;
    private String alumno;

    public Inscripcion(String alumno) {
        this.alumno = alumno;
        // Por defecto, una nueva inscripción empieza en la lista de espera.
        this.estadoActual = new EstadoEnEspera();
        System.out.println(alumno + " ha solicitado inscripción. Estado inicial: En Espera.");
    }

    // Metodo para cambiar de estado
    public void setEstado(EstadoInscripcion nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }

    // Delega las acciones al objeto de estado actual
    public void aprobar() {
        estadoActual.aprobar(this);
    }

    public void cancelar() {
        estadoActual.cancelar(this);
    }

    public void ponerEnEspera() {
        estadoActual.ponerEnEspera(this);
    }
}
