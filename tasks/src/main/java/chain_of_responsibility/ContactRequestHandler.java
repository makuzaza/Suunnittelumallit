package chain_of_responsibility;

public class ContactRequestHandler extends Handler {

    @Override
    public void handle(Message message) {
        if (message.getType() == MessageType.CONTACT_REQUEST) {
            // TASK 2: "contact requests can be forwarded to the appropriate department"
            System.out.println("ContactRequestHandler: request from " + message.getSenderEmail()
                    + " forwarded to customer service.");
        } else {
            System.out.println("ContactRequestHandler: Not my message. Sending to next handler.");
            super.handle(message);
        }
    }
}