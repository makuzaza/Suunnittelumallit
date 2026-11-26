package mediator;

import java.util.HashMap;
import java.util.Map;

public class ChatHub implements ChatMediator {

    private Map<String, ChatController> clients = new HashMap<>();

    @Override
    public void register(ChatController controller) {
        clients.put(controller.getUsername(), controller);
    }

    @Override
    public void sendMessage(String from, String to, String message) {
        ChatController recipient = clients.get(to);
        if (recipient != null) {
            recipient.receiveMessage(from, message);
        }
    }
}
