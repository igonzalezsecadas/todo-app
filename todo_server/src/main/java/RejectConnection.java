import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;

public class RejectConnection implements Runnable {
    Socket clientSocket;

    RejectConnection(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    public void run() {
        try (PrintStream ps = new PrintStream(clientSocket.getOutputStream())) {
            ps.println("There are no licenses left, disconnecting from the server.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
