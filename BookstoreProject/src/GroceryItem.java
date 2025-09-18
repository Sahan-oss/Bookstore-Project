class GroceryItem implements Item {
    private final double price;

    public GroceryItem(double price) { this.price = price; }

    public double getPrice() { return price; }
}