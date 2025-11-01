class EmailNotification implements NotificationStrategy {
    public void sendNotification(String subscriberName, String articleTitle) {
        System.out.println("Sending EMAIL to " + subscriberName + " about: " + articleTitle);
    }
}