package Mediator;

public class UsuarioConcreto extends Usuario {

    public UsuarioConcreto(ChatMediator mediador, String nombre) {
        super(mediador, nombre);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println(this.nombre + " envía: " + mensaje);
        // Al enviar, el usuario no se lo manda a nadie directamente.
        // Se lo entrega al mediador para que él se encargue.
        mediador.enviarMensaje(mensaje, this);
    }

    @Override
    public void recibir(String mensaje) {
        // Al recibir, simplemente muestra el mensaje.
        System.out.println(this.nombre + " recibe: " + mensaje);
    }
}
