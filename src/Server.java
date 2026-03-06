import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private int porta;

    public Server(int porta){
        this.porta = porta;
        //instanza oggetto serversocket
        try {
            serverSocket = new ServerSocket(porta);
        } catch (IOException e) {
            System.err.println("il server non riesce a mettersi in ascolto");

        }

    }
    public void leggi(){

    }

    public void scrivi(){

    }

    public void chiudi(){

    }

    public void termina(){

    }
}

