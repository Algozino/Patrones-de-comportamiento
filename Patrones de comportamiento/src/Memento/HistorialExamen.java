package Memento;

import java.util.Stack;

// Este es el Caretaker. Administra los Mementos pero no sabe qué contienen.
public class HistorialExamen {
    private Stack<Memento> historial = new Stack<>();

    public void guardarEstado(Memento memento) {
        historial.push(memento);
    }

    public Memento recuperarUltimoEstado() {
        if (!historial.isEmpty()) {
            return historial.pop();
        }
        return null;
    }
}
