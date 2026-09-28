package chain_of_responsibility;

public class GeneralFeedbackHandler extends Handler {

    @Override
    public void handle(Message message) {
        System.out.println("GeneralFeedbackHandler: feedback analyzed. Thank-you reply sent to "
                + message.getSenderEmail() + ".");
    }
}
