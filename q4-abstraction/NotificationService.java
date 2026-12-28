/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 4 - Abstraction
 */
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification n : notifications) {
            String result = n.send();
            System.out.println(result);
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}