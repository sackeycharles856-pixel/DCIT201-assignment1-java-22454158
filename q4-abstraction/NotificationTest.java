// Charles Sackey, 22454158, Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567", "Final examination results are ready."));
        service.add(new EmailNotification(
                "student@ug.edu.gh", "Please check your timetable."));
        service.add(new PushNotification(
                "tok_device123", "A new notice has been posted."));
        service.add(new SmsNotification(
                "123", "Invalid recipient test."));
        service.add(new SmsNotification(
                "0241234567",
                "This SMS message is deliberately longer than 160 characters. "
                        + "It should be billed for two 160-character sections when it exceeds the first section "
                        + "and help demonstrate the SMS cost calculation."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2027-01-10 09:00");
    }
}
