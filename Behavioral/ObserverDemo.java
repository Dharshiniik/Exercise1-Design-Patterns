import java.util.*;

interface Observer {
    void update(String stock, double price);
}

interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(String stock, double price);
}

class StockMarket implements Subject {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer o) { observers.add(o); }

    @Override
    public void removeObserver(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers(String stock, double price) {
        for (Observer o : observers) {
            o.update(stock, price);
        }
    }

    public void setStockPrice(String stock, double price) {
        System.out.println("Stock " + stock + " updated to $" + price);
        notifyObservers(stock, price);
    }
}

class Trader implements Observer {
    private String name;
    public Trader(String name) { this.name = name; }

    @Override
    public void update(String stock, double price) {
        System.out.println(name + " received update: " + stock + " = $" + price);
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();
        Observer john = new Trader("John");
        Observer alice = new Trader("Alice");

        market.addObserver(john);
        market.addObserver(alice);

        market.setStockPrice("AAPL", 190.5);
    }
}
