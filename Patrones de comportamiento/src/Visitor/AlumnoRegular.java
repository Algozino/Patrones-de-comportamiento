package Visitor;

public class AlumnoRegular implements Alumno {
    private String nombre;

    public AlumnoRegular(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    // El alumno regular le dice al visitante "soy un AlumnoRegular, visítame".
    @Override
    public void aceptar(Visitor visitor) {
        visitor.visitar(this);
    }
}
