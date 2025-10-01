package Visitor;

public interface Alumno {
    void aceptar(Visitor visitor);
    String getNombre();
}
