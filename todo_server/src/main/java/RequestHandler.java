import java.util.ArrayList;

public class RequestHandler {
    private Request request;
    public String response;
    private Boolean endProgram;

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

    public void countTasks(ArrayList<String> clientList) {
        this.response = String.format("There are %s tasks in the list.", clientList.size());
    }

    public void endClient() {
        this.endProgram = true;
        this.response = "Closing the connection";
    }

    public void addTask(ArrayList<String> clientList) {
        if (!clientList.contains(request.content)) {
            clientList.add(request.content);
            this.response = "Task added";
        } else {
            this.response = "Task already in the list";
        }
    }

    public void removeTask(ArrayList<String> clientList) {
        if (clientList.contains(request.content)) {
            clientList.remove(request.content);
            this.response = "Task removed";
        } else {
            this.response = "Couldn't remove the task";
        }
    }
}
