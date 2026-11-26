package mediator;

public interface ChatMediator {
    void register(ChatController controller);
    void sendMessage(String from, String to, String message);
}
