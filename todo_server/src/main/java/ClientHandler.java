import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class ClientHandler extends Thread {
    private Semaphore semaphore;
    private Socket clientConnection;
    private ArrayList<String> clientList = new ArrayList<>();
    private Boolean isRunning;

    ClientHandler(Socket clientConnection, Semaphore semaphore) {
        this.semaphore = semaphore;
        this.clientConnection = clientConnection;
        this.isRunning = true;
    }

    @Override
    public void run() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(clientConnection.getInputStream()));
            PrintStream ps = new PrintStream(clientConnection.getOutputStream())) {

            ps.println("Client connected to the server\nEND_RESPONSE");

            while(isRunning) {
                Request request = new Request(br.readLine());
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
