import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class MessageManagerTest {

    @Test
    public void testSentMessagesArray() {
        ArrayList<Message> sentMessages = new ArrayList<>();
        sentMessages.add(new Message("+27834557896", "Did you get the cake?"));
        sentMessages.add(new Message("0838884567", "It is dinner time!"));

        assertEquals("Did you get the cake?", sentMessages.get(0).getMessageText());
        assertEquals("It is dinner time!", sentMessages.get(1).getMessageText());
    }

    @Test
    public void testLongestMessage() {
        ArrayList<Message> messages = new ArrayList<>();
        messages.add(new Message("+27834557896", "Did you get the cake?"));
        messages.add(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time."));
        messages.add(new Message("+27834484567", "Yohoooo, I am at your gate."));

        String longest = "";
        for (Message m : messages) {
            if (m.getMessageText().length() > longest.length()) {
                longest = m.getMessageText();
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    @Test
    public void testSearchMessageID() {
        ArrayList<Message> messages = new ArrayList<>();
        messages.add(new Message("0838884567", "It is dinner time!"));

        String found = "";
        for (Message m : messages) {
            if (m.getRecipientNumber().equals("0838884567")) {
                found = m.getMessageText();
            }
        }
        assertEquals("It is dinner time!", found);
    }

    @Test
    public void testSearchRecipient() {
        ArrayList<Message> messages = new ArrayList<>();
        messages.add(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time."));
        messages.add(new Message("+27838884567", "Ok, I am leaving without you."));

        int count = 0;
        for (Message m : messages) {
            if (m.getRecipientNumber().equals("+27838884567")) count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void testDeleteMessage() {
        ArrayList<Message> messages = new ArrayList<>();
        Message.resetCounter();
        messages.add(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time."));

        String hashToDelete = messages.get(0).getMessageHash();
        messages.removeIf(m -> m.getMessageHash().equals(hashToDelete));

        assertEquals(0, messages.size());
    }
}