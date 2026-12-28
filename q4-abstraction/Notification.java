/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 4 - Abstraction
 */
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }
    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: Invalid recipient (" + recipient + ") for " + getChannel();
        }
        String truncatedMsg = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("[%s] To: %s | Msg: %s | Cost: $%.2f", getChannel(), recipient, truncatedMsg, getCost());
    }
}