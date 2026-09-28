package chain_of_responsibility;

public class Main {

    public static void main(String[] args) {

        Handler firstHandler;

        Handler compensationHandler = new CompensationClaimHandler();
        Handler contactHandler = new ContactRequestHandler();
        Handler suggestionHandler = new DevelopmentSuggestionHandler();
        Handler generalHandler = new GeneralFeedbackHandler();
        compensationHandler.setNextHandler(contactHandler);
        contactHandler.setNextHandler(suggestionHandler);
        suggestionHandler.setNextHandler(generalHandler);
        firstHandler = compensationHandler;

        Message message1 = new Message(MessageType.COMPENSATION_CLAIM, "My package arrived broken.", "anna@example.com");
        firstHandler.handle(message1);
        System.out.println();

        Message message2 = new Message(MessageType.CONTACT_REQUEST, "Please call me.", "mikko@example.com");
        firstHandler.handle(message2);
        System.out.println();

        Message message3 = new Message(MessageType.DEVELOPMENT_SUGGESTION, "Add a dark mode.", "sara@example.com");
        firstHandler.handle(message3);
        System.out.println();

        Message message4 = new Message(MessageType.GENERAL_FEEDBACK, "Good service!", "emma@example.com");
        firstHandler.handle(message4);
    }
}