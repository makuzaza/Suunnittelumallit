package chain_of_responsibility;

public class DevelopmentSuggestionHandler extends Handler {

    @Override
    public void handle(Message message) {
        if (message.getType() == MessageType.DEVELOPMENT_SUGGESTION) {
            System.out.println("DevelopmentSuggestionHandler: suggestion \"" + message.getContent()
                    + "\" logged with normal priority.");
        } else {
            System.out.println("DevelopmentSuggestionHandler: Not my message. Sending to next handler.");
            super.handle(message);
        }
    }
}