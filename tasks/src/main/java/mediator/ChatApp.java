package mediator;

import javafx.application.Application;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChatApp extends Application {

    @Override
    public void start(Stage ignored) {
        ChatHub hub = new ChatHub();

        List<String> usernames = Arrays.asList("Alice", "Bob", "Charlie");

        // all three clients must be in the hub before any window opens
        List<ChatController> controllers = new ArrayList<>();
        for (String username : usernames) {
            controllers.add(new ChatController(username, hub));
        }

        // open a window for each client with all usernames except their own
        for (ChatController controller : controllers) {
            List<String> others = new ArrayList<>(usernames);
            others.remove(controller.getUsername());
            new ChatWindow(controller, others).show();
        }
    }
}
