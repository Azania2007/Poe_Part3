import java.util.ArrayList;
public class MessageManager {



        public static ArrayList<String> sentMessages = new ArrayList<>();
        public static ArrayList<String> disregardedMessages = new ArrayList<>();
        public static ArrayList<Message> storedMessages = new ArrayList<>();
        public static ArrayList<String> messageHashes = new ArrayList<>();
        public static ArrayList<String> messageIDs = new ArrayList<>();



        public static void initializeData() {

            Message m1 = new Message("+27838884567",
                    "It is dinner time!");

            Message m2 = new Message(
                    "+27838884567",
                    "Did you get the cake?");

            Message m3 = new Message(
                    "+27835551234",
                    "Where are you? You are late! I have asked you to be on time.");

            storedMessages.add(m1);
            storedMessages.add(m2);
            storedMessages.add(m3);

            sentMessages.add("Did you get the cake?");
            sentMessages.add("It is dinner time!");

            messageHashes.add("HASH001");
            messageHashes.add("HASH002");
            messageHashes.add("HASH003");

            messageIDs.add("0838884567");
            messageIDs.add("0838884568");
            messageIDs.add("0838884569");
        }

        // a)
        public static void displaySendersRecipients() {
            for (Message msg : storedMessages) {
                System.out.println("Recipient: " + msg.getRecipientNumber());
            }
        }

        // b)
        public static String displayLongestMessage() {

            String longest = "";

            for (Message msg : storedMessages) {
                if (msg.getMessageText().length() > longest.length()) {
                    longest = msg.getMessageHash();
                }
            }

            return longest;
        }

        // c)
        public static String searchByMessageID(String id) {

            for (Message msg : storedMessages) {
                if (msg.getMessageID().equals(id)) {
                    return msg.getMessageID();
                }
            }

            return "Message not found";
        }

        // d)
        public static ArrayList<Message> searchByRecipient(String recipient) {

            ArrayList<Message> results = new ArrayList<>();

            for (Message msg : storedMessages) {
                if (msg.getRecipientNumber().equals(recipient)) {
                    results.add(msg);
                }
            }

            return results;
        }

        // e)
        public static String deleteByHash(String hash) {

            for (int i = 0; i < storedMessages.size(); i++) {

                if (storedMessages.get(i).getMessageHash().equals(hash)) {
                    storedMessages.remove(i);
                    return "successfully deleted";
                }
            }

            return "Message not found";
        }

        // f)
        public static void displayReport() {

            System.out.println("MESSAGE REPORT");

            for (Message msg : storedMessages) {
                System.out.println(msg);
                System.out.println("-------------------");
            }
        }
    }

