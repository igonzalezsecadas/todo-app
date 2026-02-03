import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    static String host = "localhost";
    static int port = 1234;

    public static void main(String[] args) {
        try {
            // Intenta establecer conexión con el servidor en el puerto y host indicados
            Socket clientSocket = new Socket();
            InetSocketAddress adrss = new InetSocketAddress(host, port);
            clientSocket.connect(adrss);

            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintStream ps = new PrintStream(clientSocket.getOutputStream());
            Scanner in = new Scanner(System.in);

            // Escuchar una respuesta del servidor respecto al intento de conexión
            String connectionLine;
            while (!(connectionLine = br.readLine()).equals("END_RESPONSE")) {
                System.out.println(connectionLine);
            }

            // Inicio del bucle para enviar solicitudes al servidor y recibir y validar respuestas.
            String input = "";
            String response;
            do {
                // Introducir una instrucción y enviarla al servidor mediante PrintStream
                System.out.println("Input an instruction (add, remove, list, count, end): ");
                input = in.nextLine();
                ps.println(input);

                // Recibir y mostrar la respuesta del servidor
                while (!(response = br.readLine()).equals("END_RESPONSE")) {
                    System.out.println(response);
                }
            } while (!input.equals("end")); // El bucle de programa se cierra cuando se introduce "end" y el servidor valida la desconexión
            clientSocket.close();
            br.close();
            ps.close();
            System.out.println("Closing client . . .");
        } catch (IOException | NullPointerException _) {
        }
    }
}
