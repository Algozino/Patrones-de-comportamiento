package Memento;

public class Main {
    public static void main(String[] args) {
        // Se crean el objeto cuyo estado se guardará (Originador) y el que guardará el historial (Caretaker)
        Examen examen = new Examen();
        HistorialExamen historial = new HistorialExamen();

        // El alumno responde la primera pregunta
        examen.escribirRespuesta("Respuesta a la pregunta 1");
        examen.mostrarRespuestas();

        // Se guarda el estado actual en el historial
        historial.guardarEstado(examen.guardar());
        System.out.println("-------------------------- Estado guardado ---------------------------------");

        // El alumno responde la segunda pregunta
        examen.escribirRespuesta("Respuesta a la pregunta 2");
        examen.mostrarRespuestas();

        // El alumno se equivocó y quiere deshacer su última respuesta
        // Se restaura el último estado guardado desde el historial
        System.out.println("-------------------------- Restaurando estado anterior ---------------------");
        Memento estadoAnterior = historial.recuperarUltimoEstado();
        if (estadoAnterior != null) {
            examen.restaurar(estadoAnterior);
        }

        examen.mostrarRespuestas();
    }
}
