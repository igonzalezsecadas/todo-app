import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Semaphore;

public class Server {
    static Semaphore semaphore;

    public static void main(String[] args) {
        // Crea el Socket del servidor y carga la configuración mediante una clase Concfiguracion
        try (ServerSocket serverSocket = new ServerSocket()){
            Configuration config = new Configuration("config.properties");

            // Establece la dirección del Socket en base a los parametros de configuracion
            InetSocketAddress addr = new InetSocketAddress(config.host, config.port);
            serverSocket.bind(addr);
            System.out.println("Server started");

            // Crear un Semaphore con el numero maximo de licencias especificado en la configuracion
            semaphore = new Semaphore(config.max_licenses);

            // Loop para escuchar posibles conexiones de clientes al servidor
            while (true) {
                Socket clientSocket = serverSocket.accept();

                // En base a un Semaphore, administra las licencias de conexion y acepta o rechaza conexiones
                if (semaphore.tryAcquire()) {
                    System.out.println("Client connected, licenses left: " + semaphore.availablePermits());
                    // Se crea una conexion con un cliente en un hilo mediante la clase ClientHandler
                    new ClientHandler(clientSocket, semaphore).start();
                } else {
                    System.out.println("Max clients reached. Rejecting connection to latest client.");
                    // Se comunica al cliente que se rechaza su conexion mediante un hilo de la clase RejectConnection
                    new RejectConnection(clientSocket).run();
                    clientSocket.close();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

