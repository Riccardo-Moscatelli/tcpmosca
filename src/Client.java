import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private String nome;
    private String colore;
    private Socket socket;
    private BufferedReader br;
    private PrintWriter pw;

    public Client(String nome, String colore) {
        this.nome = nome;
        this.colore = colore;
    }

    public Client(String nome) {
        this.nome = nome;
    }

    public int connetti(String nomeServer, int portaServer) {

        try {

            socket = new Socket(nomeServer, portaServer);

            br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            pw = new PrintWriter(
                    socket.getOutputStream(), true);

            System.out.println("Connessione al server riuscita");

            return 1;

        } catch (IOException e) {

            throw new RuntimeException(e);

        }
    }

    public void chat() {

        Scanner scanner = new Scanner(System.in);
        String messaggio;

        try {

            while (true) {

                System.out.print("CLIENT scrivi: ");
                messaggio = scanner.nextLine();

                pw.println(messaggio);

                if (messaggio.equalsIgnoreCase("esci")) {
                    break;
                }

                String risposta = br.readLine();

                System.out.println("SERVER: " + risposta);

            }

        } catch (IOException e) {

            throw new RuntimeException(e);

        }
    }

    public void chiudi() {

        try {

            socket.close();

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }
}