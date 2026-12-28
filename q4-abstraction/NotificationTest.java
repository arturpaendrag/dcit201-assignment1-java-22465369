// Name: Midodzi Emmanuel Mawuli
// Student ID: 22465369
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: Your Object-Oriented Programming assignment is due this Friday at 11:59 PM. "
                + "Please ensure all Java files compile cleanly without package statements and include a README file explaining your design choices.";

        service.add(new SmsNotification("0241234567", "Class starts at 8:00 AM tomorrow."));
        service.add(new SmsNotification("0509876543", longSms));
        service.add(new EmailNotification("student@htu.edu.gh", "Exam timetable has been released on the portal."));
        service.add(new PushNotification("tok_abc123456", "New lecture slides uploaded!"));
        service.add(new EmailNotification("invalid-email", "This should fail validation."));

        System.out.println("--- Sending All ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-30 09:00");
    }
}