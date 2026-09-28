package chain_of_responsibility;

public class CompensationClaimHandler extends Handler {

    @Override
    public void handle(Message message) {
        if (message.getType() == MessageType.COMPENSATION_CLAIM) {
            System.out.println("CompensationClaimHandler: claim from " + message.getSenderEmail()
                    + " reviewed and approved.");
        } else {
            System.out.println("CompensationClaimHandler: Not my message. Sending to next handler.");
            super.handle(message);
        }
    }
}