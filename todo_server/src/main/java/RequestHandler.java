import java.util.ArrayList;

public class RequestHandler {
    private Request request;
    public String response;
    private Boolean endProgram;

    // Cuando se recibe una request, se crea el objeto que la va a manejar
    RequestHandler(Request request) {
        this.endProgram = false;
        if (request.instruction != null) {
            this.request = request;
        } else {
            this.response = "Invalid request";
        }
    }

    public void setRequest(Request request) {
        this.request = request;
    }

    public String getResponse() {
        return this.response;
    }

    public Boolean getEndProgram() {
        return this.endProgram;
    }

    // En base al atributo instruction de una Request, se ejecuta un metodo o otro, dependiendo de la solicitud del cliente
    // El atributo de clase response será la linea de texto que se enviará al cliente como respuesta despues de procesar una petición
    public void execute(ArrayList<String> clientList) {
        switch (request.instruction) {
            case "add": addTask(clientList); break;
            case "remove": removeTask(clientList); break;
            case "list": listClientTasks(clientList); break;
            case "count": countTasks(clientList); break;
            case "end": endClient(); break;
            default: this.response = "Invalid request";
        }
    }

    // Establece la respuesta al cliente como la lista de tareas
    public void listClientTasks(ArrayList<String> clientList) {
        if (!clientList.isEmpty()) {
            this.response = "TODO LIST:\n";
            for (String s : clientList) {
                this.response = this.response.concat(s + "\n");
            }
        } else {
            this.response = "List is empty";
        }
    }

    // Establece la respuesta al cliente como la cuenta del numero de tareas
    public void countTasks(ArrayList<String> clientList) {
        this.response = String.format("There are %s tasks in the list.", clientList.size());
    }

    // Establece la respuesta al cliente que se va a cerrar el programa
    public void endClient() {
        this.endProgram = true;
        this.response = "Closing the connection";
    }

    // Añade una tarea que haya enviado el cliente y establece una respuesta afirmativa o negativa.
    public void addTask(ArrayList<String> clientList) {
        if (!clientList.contains(request.content)) {
            clientList.add(request.content);
            this.response = "Task added";
        } else {
            this.response = "Task already in the list";
        }
    }

    // Elimina de la lista de tareas la tarea indicada por la petición en caso de que exista
    public void removeTask(ArrayList<String> clientList) {
        if (clientList.contains(request.content)) {
            clientList.remove(request.content);
            this.response = "Task removed";
        } else {
            this.response = "Couldn't remove the task";
        }
    }
}
