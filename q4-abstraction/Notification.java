// Charles Sackey, 22454158, Question 4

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
            return "FAILED: Invalid recipient";
        }

        String preview = message == null ? "" : message;
        if (preview.length() > 30) {
            preview = preview.substring(0, 30) + "...";
        }
        return getChannel() + " | " + recipient + " | " + preview
                + " | GHS " + String.format("%.2f", getCost());
    }
}
