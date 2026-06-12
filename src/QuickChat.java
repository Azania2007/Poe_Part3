import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuickChat {

    static Login login = new Login();
    static List<Message> messages = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void sendMessageFlow() {
        System.out.print("Enter recipient number (+27...): ");
        String recipient = scanner.nextLine();
        Message tmpCell = new Message(recipient, "test");
        System.out.println(tmpCell.checkRecipientCell());
        Message.resetCounter();

        System.out.print("Enter your message (max 250 chars): ");
        String messageText = scanner.nextLine();
        Message tmpLen = new Message(recipient, messageText);
        System.out.println(tmpLen.checkMessageLength());
        Message.resetCounter();

        Message msg = new Message(recipient, messageText);
        System.out.println("Message ID: " + msg.getMessageID());
        System.out.println("Message Hash: " + msg.getMessageHash());

        System.out.println("1) Send  2) Discard  3) Store");
        String action = scanner.nextLine().trim();

        if (action.equals("1")) {
            System.out.println(msg.sendMessage());
            System.out.println(msg.printMessage());
        } else if (action.equals("2")) {
            System.out.println(msg.disregardMessage());
        } else {
            System.out.println("Message stored successfully");
            MessageStorage.storeAsText(msg);
        }
        messages.add(msg);
    }

    public static void displaySentMessages() {
        MessageStorage.printSentMessages(messages);
    }
}