public class Mainserver {
    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Server started on port " + port);
        Server s = new Server(port);
        s.attendi();
        s.chat();
        s.chiudi();
        s.termina();
    }
}