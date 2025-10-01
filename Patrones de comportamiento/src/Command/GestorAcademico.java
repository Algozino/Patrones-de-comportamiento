package Command;

public class GestorAcademico {

    public void inscribirCurso(String alumno, String curso) {
        System.out.println("Inscribiendo a " + alumno + " en el curso " + curso);
    }

    public void abandonarCurso(String alumno, String curso) {
        System.out.println("Dando de baja a " + alumno + " del curso " + curso);
    }

    public void solicitarCertificado(String alumno, String curso) {
        System.out.println("Generando certificado para " + alumno + " del curso " + curso);
    }
}
