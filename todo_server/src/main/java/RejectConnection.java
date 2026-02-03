import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;

public class RejectConnection implements Runnable {
    Socket clientSocket;

    RejectConnection(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    // Este metodo establece una conexion momentanea con un cliente para comunicarle que se ha rechazado su conexion
    public void run() {
        try (PrintStream ps = new PrintStream(clientSocket.getOutputStream())) {
            ps.println("There are no licenses left, disconnecting from the server.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
