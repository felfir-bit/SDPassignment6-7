public class EmailNotificationStrategy implements NotificationStrategy {

    @Override
    public void SendNotification(String subscriberName, String articleTitle) {
        System.out.println("Send an email to: " + subscriberName);
        System.out.println("Theme: New - " + articleTitle);
        System.out.println("Dear" + subscriberName + "there is mew article" + articleTitle);
    }
}
