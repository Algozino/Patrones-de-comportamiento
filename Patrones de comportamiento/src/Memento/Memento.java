package Memento;

import java.util.ArrayList;
import java.util.List;

// Este es el Memento, la respuesta guardada
public class Memento {
    // El estado se guarda como final para que no se pueda modificar
    // una vez creado el Memento. Es como una foto inmutable.
    private final List<String> estadoGuardado;

    public Memento(List<String> estadoAGuardar) {
        this.estadoGuardado = new ArrayList<>(estadoAGuardar); // Se guarda una copia
    }

    public List<String> getEstadoGuardado() {
        return this.estadoGuardado;
    }
}
