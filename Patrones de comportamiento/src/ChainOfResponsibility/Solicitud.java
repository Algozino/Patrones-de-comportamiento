package ChainOfResponsibility;

// Con respecto al contenido de la solicitud, el texto es un poco ambiguo asi que solo se incluyo
// un atributo descripcion con lo que se desea enviar

public class Solicitud {
    private String descripcion;
    private int nivelDificultad; // 1: Fácil, 2: Intermedio, 3: Difícil

    public Solicitud(String descripcion, int nivelDificultad) {
        this.descripcion = descripcion;
        this.nivelDificultad = nivelDificultad;
    }

    public int getNivelDificultad() {
        return nivelDificultad;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
