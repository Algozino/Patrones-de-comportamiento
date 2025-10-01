package Command;

public class InscribirseCursoCommand implements Command {
    private GestorAcademico gestor;
    private String alumno;
    private String curso;

    // El constructor rellena la orden con los detalles.
    public InscribirseCursoCommand(GestorAcademico gestor, String alumno, String curso) {
        this.gestor = gestor;
        this.alumno = alumno;
        this.curso = curso;
    }

    // Al ejecutarse simplemente pasa la orden
    @Override
    public void execute() {
        gestor.inscribirCurso(alumno, curso);
    }
}
