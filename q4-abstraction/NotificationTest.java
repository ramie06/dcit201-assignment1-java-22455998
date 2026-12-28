/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification("0553526388", "Hello, this is a test message for the notification service."));
        // Invalid SMS
        service.add(new SmsNotification("12345", "Invalid recipient SMS"));
        // Long SMS (> 160 characters)
        String longMsg = "A".repeat(170);
        service.add(new SmsNotification("0244567890", longMsg));
        // Valid Email
        service.add(new EmailNotification("test@example.com", "Welcome to our service!"));
        // Invalid Email
        service.add(new EmailNotification("invalid-email", "This email should not be sent."));
        // Valid Push Notification
        service.add(new PushNotification("tok_123456789012", "You have a new notification!"));
        // Invalid Push Notification
        service.add(new PushNotification("short", "This push notification should not be sent."));

        System.out.println("--- Sending Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GH¢ %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Notifications ---");
        service.scheduleAll("2026-12-25 10:00 AM");
    }
}
        