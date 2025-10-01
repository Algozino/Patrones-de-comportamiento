package Command;

public class Main {
    public static void main(String[] args) {
        // Receptor
        GestorAcademico gestor = new GestorAcademico();

        // Invocador
        Invoker invoker = new Invoker();

        // Inscribir un alumno
        Command inscribir = new InscribirseCursoCommand(gestor, "Juancito", "Álgebra");

        // Se le da el comando al invocador
        invoker.setComando(inscribir);

        // El invocador ejecuta el comando
        invoker.ejecutarComando();

        System.out.println("------------------------------------------------------------");

        // Solicitar un certificado
        Command certificado = new SolicitarCertificadoCommand(gestor, "Pedrito", "Programación");
        invoker.setComando(certificado);
        invoker.ejecutarComando();
        System.out.println("------------------------------------------------------------");

        // Abandonar curso
        Command abandonar = new AbandonarCursoCommand(gestor, "Juanita", "Física");
        invoker.setComando(abandonar);
        invoker.ejecutarComando();
    }
}