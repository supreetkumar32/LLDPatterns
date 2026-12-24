package ObserverPattern;

public class Main {
    public static void main(String[] args) {
        Subject channel = new Subject();

        Observer user1 = new Subscriber("John");
        Observer user2 = new Subscriber("David");
        Observer user3 = new Subscriber("Alice");

        channel.subscribe(user1);
        channel.subscribe(user2);
        channel.subscribe(user3);

        channel.notifyObservers("New video uploaded!");

        channel.unsubscribe(user2);

        channel.notifyObservers("Another video uploaded!");
    }
}
