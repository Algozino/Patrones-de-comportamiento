package ChainOfResponsibility;

public interface Handler {
    void setNext(Handler next);
    boolean handle(Solicitud solicitud);
}