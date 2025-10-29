public interface Subscriber {
    void Update(String articleTitle);
    void setNotificationsStrategy(NotificationStrategy Strategy);
    String GetName();
}
