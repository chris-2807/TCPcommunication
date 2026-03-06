import java.io.IOException;
import java.net.Socket;

public class Client {
    private String nome;
    private String colore;
    private Socket socket;

    public Client(String nome){
        this.nome = nome;
    }

    public void connetti(){
        try {
            socket = new Socket("localhost", 3000);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}

