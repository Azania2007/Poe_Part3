import java.util.List;
public class MessageStorage {
    public static void printSentMessages(List<Message> messages) {
        System.out.println("MESSAGE REPORT");
        for (Message m : messages) {
            if ("Sent".equals(m.getStatus())) {
                System.out.println("----------------------------");
                System.out.println("Message ID: " + m.getMessageID());
                System.out.println("Message Hash: " + m.getMessageHash());
                System.out.println("Recipient: " + m.getRecipientNumber());
                System.out.println("Message: " + m.getMessageText());
            }
        }
    }

    public static void storeAsText(Message msg) {
        System.out.println("Message stored:" + msg.getMessageID());
    }
}

