class Order {
    int id;
    String item;
    String status;

    public Order(int id, String item) {
        this.id = id;
        this.item = item;
        this.status = "Created";
    }
}