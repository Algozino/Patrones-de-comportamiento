package Iterator;

import java.util.ArrayList;
import java.util.List;

public class Alumno {
    private String nombre;
    private List<Curso> cursosInscritos = new ArrayList<>();

    public Alumno(String nombre) {
        this.nombre = nombre;
    }

    public void agregarCurso(Curso curso) {
        cursosInscritos.add(curso);
    }

    public CursoIterator crearIterator() {
        return new AlumnoIterator(this.cursosInscritos);
    }

    public String getNombre() {
        return nombre;
    }
}