import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Properties;
import java.util.Scanner;

public class Client {
    static String host = "localhost";
    static int port = 1234;

    public static void main(String[] args) {
        try {
            Socket clientSocket = new Socket();
            InetSocketAddress adrss = new InetSocketAddress(host, port);
            clientSocket.connect(adrss);

            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintStream ps = new PrintStream(clientSocket.getOutputStream());
            Scanner in = new Scanner(System.in);


            String connectionLine;
            while (!(connectionLine = br.readLine()).equals("END_RESPONSE")) {
                System.out.println(connectionLine);
            }

            String input = "";
            String response;
            do {
                System.out.println("Input an instruction (add, remove, list, count, end): ");
                input = in.nextLine();
                ps.println(input);

                while (!(response = br.readLine()).equals("END_RESPONSE")) {
                    System.out.println(response);
                }
            } while (!input.equals("end"));
            clientSocket.close();
            br.close();
            ps.close();
            System.out.println("Closing client . . .");
        } catch (IOException | NullPointerException _) {

        }
    }
}
