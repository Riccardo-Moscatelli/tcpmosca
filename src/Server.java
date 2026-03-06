import java.io.*;
import java.net.BindException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;
    private final int porta;
    private BufferedReader br;
    private PrintWriter pw;

    public Server(int porta) {

        this.porta = porta;

        try {
            serverSocket = new ServerSocket(porta);
        } catch (IOException e) {
            System.err.println("Impossibile avviare il server");
        }
    }

    public Socket attendi() {
        try {
            System.out.println("Il server è in ascolto");
            clientSocket = serverSocket.accept();
            br = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            pw = new PrintWriter(
                    clientSocket.getOutputStream(), true);
            System.out.println("Client connesso");
        }
        catch (BindException b) {
            throw new RuntimeException(b.getMessage());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        return clientSocket;
    }
    public void chat() {
        Scanner scanner = new Scanner(System.in);
        String messaggio;
        try {
            while (true) {
                messaggio = br.readLine();
                if (messaggio.equalsIgnoreCase("esci")) {
                    System.out.println("Il client ha chiuso la comunicazione");
                    break;
                }
                System.out.println("CLIENT: " + messaggio);
                System.out.print("SERVER scrivi: ");
                String risposta = scanner.nextLine();
                pw.println(risposta);
                if (risposta.equalsIgnoreCase("esci")) {
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void chiudi() {
        try {
            clientSocket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void termina() {
        try {
            serverSocket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}