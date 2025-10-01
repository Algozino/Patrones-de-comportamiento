package Command;

// Comando para solicitar un certificado
public class SolicitarCertificadoCommand implements Command {
    private GestorAcademico gestor;
    private String alumno;
    private String curso;

    public SolicitarCertificadoCommand(GestorAcademico gestor, String alumno, String curso) {
        this.gestor = gestor;
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void execute() {
        gestor.solicitarCertificado(alumno, curso);
    }
}
