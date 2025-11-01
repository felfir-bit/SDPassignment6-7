class SMSNotification implements NotificationStrategy {
    public void sendNotification(String subscriberName, String articleTitle) {
        System.out.println("Sending SMS to " + subscriberName + " about: " + articleTitle);
    }
}