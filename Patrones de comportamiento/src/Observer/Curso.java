package Observer;

import java.util.ArrayList;
import java.util.List;

public class Curso implements Subject {
    private String nombre;
    private List<Observer> observadores = new ArrayList<>();
    private String ultimoAviso;

    public Curso(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void addObserver(Observer observer) {
        observadores.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observadores.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Recorre su lista de suscriptores y les envía la notificación.
        for (Observer observer : observadores) {
            observer.update(ultimoAviso);
        }
    }

    // Este metodo cambia el estado y dispara la notificación.
    public void publicarNuevoAviso(String aviso) {
        System.out.println("\nAVISO NUEVO en el curso " + nombre + ". Notificando suscriptores...");
        this.ultimoAviso = aviso;
        notifyObservers();
    }
}
