class OrderFactory {
    private static int counter = 1;

    public static Order createOrder(String item) {
        return new Order(counter++, item);
    }
}