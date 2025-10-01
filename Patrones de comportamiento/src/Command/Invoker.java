package Command;

public class Invoker {
    private Command comando;

    public void setComando(Command comando) {
        this.comando = comando;
    }

    //Metodo para pasar la orden
    public void ejecutarComando() {
        comando.execute();
    }
}
