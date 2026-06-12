// messageChat functionality is handled in QuickChat.java
public class MessageChat {
    public class Message {
        private String messageID;
        private String recipient;
        private String message;
        private String hash;

        public Message(String messageID, String recipient, String message, String hash) {
            this.messageID = messageID;
            this.recipient = recipient;
            this.message = message;
            this.hash = hash;
        }

        public String getMessageID() {
            return messageID;
        }

        public String getRecipient() {
            return recipient;
        }

        public String getMessage() {
            return message;
        }

        public String getHash() {
            return hash;
        }

        @Override
        public String toString() {
            return "Hash: " + hash +
                    "\nRecipient: " + recipient +
                    "\nMessage: " + message;
        }
    }
}