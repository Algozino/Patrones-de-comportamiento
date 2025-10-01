package ChainOfResponsibility;

public class Main {
    public static void main(String[] args) {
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
    }
}
