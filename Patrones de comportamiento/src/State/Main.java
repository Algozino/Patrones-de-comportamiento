package State;

public class Main {
    public static void main(String[] args) {
        // Se crea una nueva inscripción, que comienza "En Espera".
        Inscripcion inscripcion = new Inscripcion("Juancito");
        System.out.println("---------------------------");

        // Se intenta poner en espera de nuevo (no debería hacer nada).
        inscripcion.ponerEnEspera();
        System.out.println("---------------------------");

        // Se aprueba la inscripción.
        inscripcion.aprobar();
        System.out.println("---------------------------");

        // Se cancela la inscripción.
        inscripcion.cancelar();
        System.out.println("---------------------------");

        // Se intenta aprobar la inscripción cancelada (no debería hacer nada).
        inscripcion.aprobar();
    }
}
