// Charles Sackey, 22454158, Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }
        int at = recipient.indexOf('@');
        int dot = at >= 0 ? recipient.indexOf('.', at) : -1;
        return at >= 0 && dot > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email for " + getRecipient() + " at " + dateTime;
    }
}
