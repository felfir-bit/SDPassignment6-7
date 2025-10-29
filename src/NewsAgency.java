import java.util.ArrayList;
import java.util.List;

// Новостное агентство (ИЗДАТЕЛЬ) - уведомляет всех подписчиков
public class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();

    // Метод для подписки
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println("✅ " + subscriber.GetName() + " подписался на новости");
    }

    // Метод для отписки
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println("❌ " + subscriber.GetName() + " отписался от новостей");
    }

    // Главный метод - опубликовать новость и уведомить всех
    public void publishArticle(String articleTitle) {
        System.out.println("\n📢 ВЫШЛА НОВАЯ СТАТЬЯ: " + articleTitle);
        System.out.println("Уведомляем " + subscribers.size() + " подписчиков...");

        // УВЕДОМЛЯЕМ ВСЕХ ПОДПИСЧИКОВ - вот он, Observer Pattern!
        for (Subscriber subscriber : subscribers) {
            subscriber.Update(articleTitle);
        }
    }
}