package Observer;

public class Alumno implements Observer {
    private String nombre;

    public Alumno(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void update(String mensaje) {
        // Así reacciona el alumno al recibir la notificación.
        System.out.println(">> Hola " + nombre + ", tienes un nuevo aviso: " + mensaje);
    }
}
