public class Main {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        Subscriber daniyal = new Subscriber("Daniyal", new EmailNotification());
        Subscriber arsen = new Subscriber("Arsen", new SMSNotification());
        Subscriber abuka = new Subscriber("Abuka", new PushNotification());

        agency.subscribe(daniyal);
        agency.subscribe(arsen);
        agency.subscribe(abuka);

        agency.publishArticle("Java Programming News");
        agency.publishArticle("Weather Update");

        System.out.println("\nChanging Daniyal's notification to SMS...");
        daniyal.setNotificationStrategy(new SMSNotification());

        agency.publishArticle("Sports News");

        System.out.println("\nUnsubscribing Arsen...");
        agency.unsubscribe(arsen);

        agency.publishArticle("Technology Update");
    }
}