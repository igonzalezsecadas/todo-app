import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

// Clase que invoca un hilo para manejar la conexión de un cliente especifico con el servidor
public class ClientHandler extends Thread {
    private Semaphore semaphore;
    private Socket clientConnection;
    private ArrayList<String> clientList = new ArrayList<>();
    private Boolean isRunning;

    // Para construir esta clase hace falta el SemaPhore y un Socket
    ClientHandler(Socket clientConnection, Semaphore semaphore) {
        this.semaphore = semaphore;
        this.clientConnection = clientConnection;
        this.isRunning = true;
    }

    // Hereda de Thread el metodo run()
    @Override
    public void run() {
        // Se instancian los objetos para comunicarse con el cliente
        try (BufferedReader br = new BufferedReader(new InputStreamReader(clientConnection.getInputStream()));
            PrintStream ps = new PrintStream(clientConnection.getOutputStream())) {

            // Se devuelve al cliente una confirmación de la conexión exitosa
            ps.println("Client connected to the server\nEND_RESPONSE");

            // Se inicia un bucle que escuchara peticiones del cliente, las parseará y las ejecutará.
            while(isRunning) {
                // Cuando se lee una linea con el BufferedReader se crea un objeto Request, que analiza la petición del cliente
                Request request = new Request(br.readLine());

                // Una vez se recibe una petición, se crea un objeto que la valide y ejecute.
                RequestHandler requestHandler = new RequestHandler(request);
                requestHandler.execute(this.clientList);
                    if (requestHandler.getEndProgram()) {
                        ps.println(requestHandler.response + "\nEND_RESPONSE");
                        clientConnection.close();
                        this.isRunning = false;
                    } else {
                        ps.println(requestHandler.response + "\nEND_RESPONSE");
                    }
            }
        } catch (IOException e) {
            System.out.println("Client disconnected");
        } finally {
            semaphore.release();
        }
    }
}
