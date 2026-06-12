import org.junit.Test;
import static org.junit.Assert.*;

public class MessageAppTest {

    @Test
    public void testMessageLengthValid() {
        Message msg = new Message("+27718693002", "Hi Siya");
        assertEquals("Message ready to send.", msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthTooLong() {
        Message msg = new Message("+27718693002", "A".repeat(260));
        assertTrue(msg.checkMessageLength().contains("exceeds 250 characters"));
    }

    @Test
    public void testValidSouthAfricanNumber() {
        Message msg = new Message("+27718693002", "Hi Siya");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testInvalidSouthAfricanNumber() {
        Message msg = new Message("08575975889", "Hi Aza");
        assertFalse(msg.checkRecipientCell().equals("Cell phone number successfully captured."));
    }

    @Test
    public void testMessageHash() {
        Message.resetCounter();
        Message msg = new Message("+27718693002", "Hi Siya, can you join us for dinner tonight?");
        assertTrue(msg.getMessageHash().endsWith(":HI TONIGHT"));
    }
}