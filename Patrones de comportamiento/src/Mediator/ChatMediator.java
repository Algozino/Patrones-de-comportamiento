package Mediator;

public interface ChatMediator {
    void agregarUsuario(Usuario usuario);
    void enviarMensaje(String mensaje, Usuario remitente);
}
