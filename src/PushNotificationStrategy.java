public class PushNotificationStrategy implements NotificationStrategy{

    @Override
    public void SendNotification(String subscriberName, String articleTitle) {
        System.out.println("PUSH notification for: " + subscriberName);
        System.out.println("   Title: " + articleTitle);
        System.out.println("   Text: Notification about a new title");
    }
}
