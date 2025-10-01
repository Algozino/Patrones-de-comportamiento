package Memento;

import java.util.ArrayList;
import java.util.List;

public class Examen {
    private List<String> respuestas;

    public Examen() {
        this.respuestas = new ArrayList<>();
    }

    public void escribirRespuesta(String respuesta) {
        this.respuestas.add(respuesta);
    }

    public List<String> getRespuestas() {
        return new ArrayList<>(respuestas); // Devolvemos una copia para proteger el estado original
    }

    // Crea un "archivo de guardado" (Memento) con el estado actual
    public Memento guardar() {
        return new Memento(new ArrayList<>(this.respuestas));
    }

    // Restaura su estado a partir del Memento
    public void restaurar(Memento memento) {
        this.respuestas = memento.getEstadoGuardado();
    }

    public void mostrarRespuestas() {
        System.out.println("Respuestas actuales: " + respuestas);
    }
}
