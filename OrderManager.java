import java.util.*;

class OrderManager {

    private static OrderManager instance;

    private List<Order> orders = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    private OrderManager() {}

    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void placeOrder(Order order) {
        orders.add(order);
        notify(order);
    }

    public void updateOrder(Order order, String status) {
        order.status = status;
        notify(order);
    }

    private void notify(Order order) {
        for (Observer o : observers) {
            o.update(order);
        }
    }
}