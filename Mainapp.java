public class Mainapp {
     public static void main(String[] args) {

        OrderManager manager = OrderManager.getInstance();

        Customer c1 = new Customer("Zeina");
        manager.addObserver(c1);

        Order order = OrderFactory.createOrder("Pizza");

        manager.placeOrder(order);

        manager.updateOrder(order, "Preparing");
        manager.updateOrder(order, "Out for delivery");
        manager.updateOrder(order, "Delivered");
    }
}
