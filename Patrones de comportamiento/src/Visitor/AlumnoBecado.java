package Visitor;

public class AlumnoBecado implements Alumno {
    private String nombre;

    public AlumnoBecado(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    // El alumno becado le dice al visitante "soy un AlumnoBecado, visítame".
    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }
}
