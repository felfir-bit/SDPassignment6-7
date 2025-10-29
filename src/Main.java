public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 ЗАПУСКАЕМ НОВОСТНОЙ ПОРТАЛ!");
        System.out.println("===============================\n");

        // 1. СОЗДАЁМ СПОСОБЫ ДОСТАВКИ (Strategy)
        NotificationStrategy email = new EmailNotificationStrategy();
        NotificationStrategy sms = new SMSnotificationStrategy();
        NotificationStrategy push = new PushNotificationStrategy();

        // 2. СОЗДАЁМ ПОДПИСЧИКОВ
        Subscriber vasya = new NewsSubscriber("Вася", email);
        Subscriber petya = new NewsSubscriber("Петя", sms);
        Subscriber anna = new NewsSubscriber("Анна", push);


        NewsAgency agency = new NewsAgency();


        agency.subscribe(vasya);
        agency.subscribe(petya);
        agency.subscribe(anna);

        System.out.println("\n--- ПЕРВАЯ НОВОСТЬ ---");

        agency.publishArticle("Новый iPhone 16 вышел!");

        System.out.println("\n--- ВАСЯ МЕНЯЕТ СПОСОБ УВЕДОМЛЕНИЙ ---");

        vasya.setNotificationsStrategy(sms);

        System.out.println("\n--- ВТОРАЯ НОВОСТЬ ---");

        agency.publishArticle("Распродажа в Apple Store!");

        System.out.println("\n--- ПЕТЯ ОТПИСЫВАЕТСЯ ---");

        agency.unsubscribe(petya);

        System.out.println("\n--- ТРЕТЬЯ НОВОСТЬ ---");

        agency.publishArticle("Новый MacBook Pro 2024!");

        System.out.println("\n ПРОГРАММА ЗАВЕРШЕНА!");
    }
}
