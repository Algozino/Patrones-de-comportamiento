package Iterator;

import java.util.List;

public class AlumnoIterator implements CursoIterator {
    private List<Curso> cursos;
    private int posicion = 0;

    public AlumnoIterator(List<Curso> cursos) {
        this.cursos = cursos;
    }

    @Override
    public boolean hasNext() {
        // Hay un siguiente si la posición actual es menor que el tamaño total de la lista.
        return posicion < cursos.size();
    }

    @Override
    public Curso next() {
        // Devuelve el curso en la posición actual y LUEGO incrementa la posición.
        return cursos.get(posicion++);
    }
}
