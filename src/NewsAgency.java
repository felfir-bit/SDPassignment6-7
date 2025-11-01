import java.util.ArrayList;
import java.util.List;

class NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();
    private List<String> articles = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void publishArticle(String title) {
        articles.add(title);
        notifySubscribers(title);
    }

    private void notifySubscribers(String articleTitle) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(articleTitle);
        }
    }

    public List<String> getArticles() {
        return articles;
    }
}