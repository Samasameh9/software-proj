class Customer implements Observer {
    String name;

    public Customer(String name) {
        this.name = name;
    }

    public void update(Order order) {
        System.out.println(name + " notified: Order " +
            order.id + " is " + order.status);
    }
}