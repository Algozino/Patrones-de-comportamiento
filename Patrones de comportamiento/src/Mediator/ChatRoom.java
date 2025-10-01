package Mediator;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements ChatMediator {
    private List<Usuario> usuarios;

    public ChatRoom() {
        this.usuarios = new ArrayList<>();
    }

    @Override
    public void agregarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
    }

    @Override
    public void enviarMensaje(String mensaje, Usuario remitente) {
        // Recorremos la lista de todos los usuarios registrados.
        for (Usuario usuario : usuarios) {
            // El mensaje se envía a todos, EXCEPTO al que lo envió.
            if (usuario != remitente) {
                usuario.recibir(mensaje);
            }
        }
    }
}