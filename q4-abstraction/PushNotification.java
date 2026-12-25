// Charles Sackey, 22454158, Question 4

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null
                && recipient.startsWith("tok_")
                && recipient.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
