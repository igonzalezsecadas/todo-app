// Clase que parsea una linea de texto proveniente del cliente y establece una instrucción y un contenido en caso de haberlo
public class Request {
    public String instruction;
    public String content;

    Request(String request) {
        String[] requestSplit = request.split(" - ", 2);
        this.instruction = requestSplit[0];
        if (requestSplit.length > 1) {
            this.content = requestSplit[1];
        }
    }
}
