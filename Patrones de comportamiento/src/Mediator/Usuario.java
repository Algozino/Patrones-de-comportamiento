package Mediator;

// Es una clase abstracta porque cada tipo de usuario (Alumno, Profesor) implementará
// la forma de enviar y recibir a su manera.
public abstract class Usuario {
    protected ChatMediator mediador;
    protected String nombre;

    public Usuario(ChatMediator mediador, String nombre) {
        this.mediador = mediador;
        this.nombre = nombre;
    }

    // Métodos abstractos que las clases hijas deberán implementar.
    public abstract void enviar(String mensaje);
    public abstract void recibir(String mensaje);
}
