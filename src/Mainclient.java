public class Mainclient {

    public static void main(String[] args) {

        Client client = new Client("Riccardo");
        client.connetti("localhost", 5000);
        client.chat();
        client.chiudi();
    }
}