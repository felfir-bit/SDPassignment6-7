class PushNotification implements NotificationStrategy {
    public void sendNotification(String subscriberName, String articleTitle) {
        System.out.println("Sending PUSH to " + subscriberName + " about: " + articleTitle);
    }
}