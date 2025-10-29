public class SMSnotificationStrategy implements NotificationStrategy{

    @Override
    public void SendNotification(String subscriberName, String articleTitle) {
        System.out.println("Send SMS to:" + subscriberName);
        System.out.println("Theme: New- " + articleTitle);
        System.out.println("Dear" + subscriberName + "There is new article: " + articleTitle);
    }
}
