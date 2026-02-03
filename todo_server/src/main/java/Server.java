import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Semaphore;

public class Server {
    static Semaphore semaphore;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket()){
            Configuration config = new Configuration("config.properties");

            InetSocketAddress addr = new InetSocketAddress(config.host, config.port);
            serverSocket.bind(addr);
            System.out.println("Server started");

            semaphore = new Semaphore(config.max_licenses);

            while (true) {
                Socket clientSocket = serverSocket.accept();

                if (semaphore.tryAcquire()) {
                    System.out.println("Client connected, licenses left: " + semaphore.availablePermits());
                    new ClientHandler(clientSocket, semaphore).start();
                } else {
                    System.out.println("Max clients reached. Rejecting connection to latest client.");
                    new RejectConnection(clientSocket).run();
                    clientSocket.close();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

