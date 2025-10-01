package Mediator;

public class Main {
    public static void main(String[] args) {
        // Se crea al Mediador.
        ChatMediator salaDeChat = new ChatRoom();

        // Se crean los usuarios.
        // Se les pasa el mediador al que pertenecen y su nombre.
        Usuario alumno1 = new UsuarioConcreto(salaDeChat, "Juancito (alumna)");
        Usuario alumno2 = new UsuarioConcreto(salaDeChat, "Pedrito (alumno)");
        Usuario profesor = new UsuarioConcreto(salaDeChat, "Javier (profesor)");

        // Los usuarios se registran en el mediador.
        salaDeChat.agregarUsuario(alumno1);
        salaDeChat.agregarUsuario(alumno2);
        salaDeChat.agregarUsuario(profesor);

        // Un usuario envía un mensaje.
        // Lucía no sabe quién más está en el chat, solo lo envía y ya.
        System.out.println("------------------------------ Prueba de Chat ------------------------------");
        alumno1.enviar("Hola a todos, ¿cuándo es el examen?");
        alumno2.enviar("Eso porfa alguien sabe");
        profesor.enviar("Muchachos fue ayer");
    }
}
