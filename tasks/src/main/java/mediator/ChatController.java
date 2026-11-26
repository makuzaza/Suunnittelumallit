package mediator;

public class ChatController {

    private String username;
    private ChatMediator mediator;
    private ChatWindow window;

    public ChatController(String username, ChatMediator mediator) {
        this.username = username;
        this.mediator = mediator;
        mediator.register(this);
    }

    public String getUsername() {
        return username;
    }

    public void setWindow(ChatWindow window) {
        this.window = window;
    }

    public void sendMessage(String to, String message) {
        mediator.sendMessage(username, to, message);
    }

    public void receiveMessage(String from, String message) {
        window.showMessage(from, message);
    }
}
