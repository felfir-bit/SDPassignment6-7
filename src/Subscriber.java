class Subscriber {
    private String name;
    private NotificationStrategy strategy;

    public Subscriber(String name, NotificationStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
    }

    public void update(String articleTitle) {
        strategy.sendNotification(name, articleTitle);
    }

    public void setNotificationStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public String getName() {
        return name;
    }
}