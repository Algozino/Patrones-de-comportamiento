import java.util.Arrays;
import java.util.List;

// Chain of Responsibility
import ChainOfResponsibility.Asistente;
import ChainOfResponsibility.Coordinador;
import ChainOfResponsibility.Handler;
import ChainOfResponsibility.Profesor;
import ChainOfResponsibility.Solicitud;

// Command
import Command.AbandonarCursoCommand;
import Command.Command;
import Command.GestorAcademico;
import Command.InscribirseCursoCommand;
import Command.Invoker;
import Command.SolicitarCertificadoCommand;

// Iterator
import Iterator.AlumnoIt;
import Iterator.CursoIterator;

// Mediator
import Mediator.ChatMediator;
import Mediator.ChatRoom;
import Mediator.Usuario;
import Mediator.UsuarioConcreto;

// Memento
import Memento.Examen;
import Memento.HistorialExamen;
import Memento.Memento;

// Observer

// State
import Observer.AlumnoOb;
import State.Inscripcion;

// Strategy
import Strategy.AlumnoSt;
import Strategy.ExamenExtra;
import Strategy.PromedioPonderado;
import Strategy.PromedioSimple;

// Template Method
import TemplateMethod.ReporteAcademico;
import TemplateMethod.ReporteAlumno;
import TemplateMethod.ReporteCurso;

// Visitor
import Visitor.AlumnoBecado;
import Visitor.AlumnoRegular;
import Visitor.AplicarBeca;
import Visitor.Visitor;
import Visitor.AlumnoVi;

public class Main {

    public static void main(String[] args) {
        System.out.println("### INICIO DE PRUEBAS DE PATRONES DE COMPORTAMIENTO ###");
        System.out.println();

        // Prueba de Chain of Responsibility
        testChainOfResponsibility();
        System.out.println();

        // Prueba de Command
        testCommand();
        System.out.println();

        // Prueba de Iterator
        testIterator();
        System.out.println();

        // Prueba de Mediator
        testMediator();
        System.out.println();

        // Prueba de Memento
        testMemento();
        System.out.println();

        // Prueba de Observer
        testObserver();
        System.out.println();

        // Prueba de State
        testState();
        System.out.println();

        // Prueba de Strategy
        testStrategy();
        System.out.println();

        // Prueba de Template Method
        testTemplateMethod();
        System.out.println();

        System.out.println("### FIN DE PRUEBAS DE PATRONES DE COMPORTAMIENTO ###");
    }

    public static void testChainOfResponsibility() {
        System.out.println("--- Prueba de Chain of Responsibility ---");
        // Creamos los manejadores (los eslabones)
        Handler asistente = new Asistente();
        Handler profesor = new Profesor();
        Handler coordinador = new Coordinador();

        // Los enlazamos en el orden correcto: Asistente -> Profesor -> Coordinador
        asistente.setNext(profesor);
        profesor.setNext(coordinador);

        // Creamos varias solicitudes para probar la cadena
        System.out.println("------------ Enviando solicitud de Nivel 1 ------------");
        Solicitud solicitudFacil = new Solicitud("No entiendo cómo funciona un bucle for.", 1);
        asistente.handle(solicitudFacil);

        System.out.println("\n------------ Enviando solicitud de Nivel 2 ------------");
        Solicitud solicitudMedia = new Solicitud("Necesito ayuda con recursividad.", 2);
        asistente.handle(solicitudMedia);
        // Notar que aqui se la envia al asistente, pero como es de dificultad 2 este se lo enviara al profesor

        System.out.println("\n------------ Enviando solicitud de Nivel 3 ------------");
        Solicitud solicitudDificil = new Solicitud("Quiero cambiarme de comisión.", 3);
        asistente.handle(solicitudDificil);

        System.out.println("\n------------ Enviando solicitud de Nivel 4 (extra) ------------");
        Solicitud solicitudImposible = new Solicitud("Problema administrativo complejo.", 4);
        asistente.handle(solicitudImposible);
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testCommand() {
        System.out.println("--- Prueba de Command ---");
        // Receptor
        GestorAcademico gestor = new GestorAcademico();

        // Invocador
        Invoker invoker = new Invoker();

        // Inscribir un alumno
        Command inscribir = new InscribirseCursoCommand(gestor, "Juancito", "Álgebra");

        // Se le da el comando al invocador
        invoker.setComando(inscribir);

        // El invocador ejecuta el comando
        invoker.ejecutarComando();

        System.out.println("------------------------------------------------------------");

        // Solicitar un certificado
        Command certificado = new SolicitarCertificadoCommand(gestor, "Pedrito", "Programación");
        invoker.setComando(certificado);
        invoker.ejecutarComando();
        System.out.println("------------------------------------------------------------");

        // Abandonar curso
        Command abandonar = new AbandonarCursoCommand(gestor, "Juanita", "Física");
        invoker.setComando(abandonar);
        invoker.ejecutarComando();
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testIterator() {
        System.out.println("--- Prueba de Iterator ---");
        // Creamos un alumno
        AlumnoIt alumno = new AlumnoIt("Carlitos");

        // Le agregamos algunos cursos
        alumno.agregarCurso(new Iterator.Curso("Programación Orientada a Objetos", 2));
        alumno.agregarCurso(new Iterator.Curso("Bases de Datos", 3));
        alumno.agregarCurso(new Iterator.Curso("Sistemas Operativos", 2));

        // Le pedimos al alumno su iterador de cursos
        CursoIterator iterador = alumno.crearIterator();

        // Usamos el iterador para recorrer la lista
        System.out.println("Cursos de " + alumno.getNombre() + ":");
        while (iterador.hasNext()) {
            Iterator.Curso curso = iterador.next();
            System.out.println("- Nombre: " + curso.getNombre() + " - Año: " + curso.getAño());
        }
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testMediator() {
        System.out.println("--- Prueba de Mediator ---");
        // Se crea al Mediador.
        ChatMediator salaDeChat = new ChatRoom();

        // Se crean los usuarios.
        // Se les pasa el mediador al que pertenecen y su nombre.
        Usuario alumno1 = new UsuarioConcreto(salaDeChat, "Juancito (alumna)");
        Usuario alumno2 = new UsuarioConcreto(salaDeChat, "Pedrito (alumno)");
        Usuario profesor = new UsuarioConcreto(salaDeChat, "Javier (profesor)");

        // Los usuarios se registran en el mediador.
        salaDeChat.agregarUsuario(alumno1);
        salaDeChat.agregarUsuario(alumno2);
        salaDeChat.agregarUsuario(profesor);

        // Un usuario envía un mensaje.
        // Lucía no sabe quién más está en el chat, solo lo envía y ya.
        System.out.println("------------------------------ Prueba de Chat ------------------------------");
        alumno1.enviar("Hola a todos, ¿cuándo es el examen?");
        alumno2.enviar("Eso porfa alguien sabe");
        profesor.enviar("Muchachos fue ayer");
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testMemento() {
        System.out.println("--- Prueba de Memento ---");
        // Se crean el objeto cuyo estado se guardará (Originador) y el que guardará el historial (Caretaker)
        Examen examen = new Examen();
        HistorialExamen historial = new HistorialExamen();

        // El alumno responde la primera pregunta
        examen.escribirRespuesta("Respuesta a la pregunta 1");
        examen.mostrarRespuestas();

        // Se guarda el estado actual en el historial
        historial.guardarEstado(examen.guardar());
        System.out.println("-------------------------- Estado guardado ---------------------------------");

        // El alumno responde la segunda pregunta
        examen.escribirRespuesta("Respuesta a la pregunta 2");
        examen.mostrarRespuestas();

        // El alumno se equivocó y quiere deshacer su última respuesta
        // Se restaura el último estado guardado desde el historial
        System.out.println("-------------------------- Restaurando estado anterior ---------------------");
        Memento estadoAnterior = historial.recuperarUltimoEstado();
        if (estadoAnterior != null) {
            examen.restaurar(estadoAnterior);
        }

        examen.mostrarRespuestas();
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testObserver() {
        System.out.println("--- Prueba de Observer ---");
        // Se crea el Sujeto (el curso).
        Observer.Curso poo = new Observer.Curso("Programación Orientada a Objetos");

        // Se crean los Observadores (los alumnos).
        AlumnoOb alumnoJuan = new AlumnoOb("Juancito");
        AlumnoOb alumnoPedro = new AlumnoOb("Pedrito");

        // Los observadores se suscriben al sujeto.
        poo.addObserver(alumnoJuan);
        poo.addObserver(alumnoPedro);

        // El sujeto cambia de estado y notifica a los observadores.
        poo.publicarNuevoAviso("El examen parcial se ha reprogramado para el viernes.");

        // Prueba de darse de baja
        poo.removeObserver(alumnoPedro);

        poo.publicarNuevoAviso("Se han publicado las notas de la práctica 1.");
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testState() {
        System.out.println("--- Prueba de State ---");
        // Se crea una nueva inscripción, que comienza "En Espera".
        Inscripcion inscripcion = new Inscripcion("Juancito");
        System.out.println("---------------------------");

        // Se intenta poner en espera de nuevo (no debería hacer nada).
        inscripcion.ponerEnEspera();
        System.out.println("---------------------------");

        // Se aprueba la inscripción.
        inscripcion.aprobar();
        System.out.println("---------------------------");

        // Se cancela la inscripción.
        inscripcion.cancelar();
        System.out.println("---------------------------");

        // Se intenta aprobar la inscripción cancelada (no debería hacer nada).
        inscripcion.aprobar();
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testStrategy() {
        System.out.println("--- Prueba de Strategy ---");
        System.out.println("--- Demostración del Patrón Strategy ---");

        List<Double> notasAlumno = Arrays.asList(8.0, 7.5, 9.0);

        // El alumno inicia con una estrategia de promedio simple
        AlumnoSt alumno = new AlumnoSt("Juancito", notasAlumno, new PromedioSimple());
        System.out.println("Nota final para " + alumno.getNombre() + " (Promedio Simple): " + alumno.calcularNotaFinal());

        // Se cambia la estrategia a promedio ponderado
        alumno.setEstrategiaCalculo(new PromedioPonderado());
        System.out.println("Nota final para " + alumno.getNombre() + " (Promedio Ponderado): " + alumno.calcularNotaFinal());

        // Se cambia la estrategia a una con examen extra
        List<Double> notasConExtra = Arrays.asList(7.0, 1.5); // 7 de base, 1.5 en el extra
        alumno.setEstrategiaCalculo(new ExamenExtra());
        System.out.println("Nota final para " + alumno.getNombre() + " (con Examen Extra): " + alumno.calcularNotaFinal());
        System.out.println();
        System.out.println("--- Fin de Prueba ---");
    }

    public static void testTemplateMethod() {
        System.out.println("--- Prueba de Template Method ---");
        System.out.println("Generando Reporte de Curso:");
        ReporteAcademico reporteCurso = new ReporteCurso();
        reporteCurso.generarReporte();
        System.out.println();

        System.out.println("Generando Reporte de Alumno:");
        ReporteAcademico reporteAlumno = new ReporteAlumno();
        reporteAlumno.generarReporte();
        System.out.println();
        System.out.println("--- Fin de Prueba ---");
    }
}
