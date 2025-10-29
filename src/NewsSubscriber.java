public class NewsSubscriber implements Subscriber{

    private String name;
    private NotificationStrategy strategy;


    public NewsSubscriber(String name, NotificationStrategy strategy){
        this.name = name;
        this.strategy = strategy;
    }
    @Override
    public void Update(String articleTitle){
        System.out.println(name + "getting a notification...");
        strategy.SendNotification(name, articleTitle);
    }
    @Override
    public void setNotificationsStrategy(NotificationStrategy NewStrategy){
        this.strategy = NewStrategy;
        System.out.println(name + "changed notification method");

    }
@Override
    public String GetName(){
        return name;
}
}
