package Command;

// Comando para abandonar un curso
public class AbandonarCursoCommand implements Command {
    private GestorAcademico gestor;
    private String alumno;
    private String curso;

    public AbandonarCursoCommand(GestorAcademico gestor, String alumno, String curso) {
        this.gestor = gestor;
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void execute() {
        gestor.abandonarCurso(alumno, curso);
    }
}
