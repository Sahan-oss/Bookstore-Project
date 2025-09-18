class Drink {
    private final String name;
    private final double price;

    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void displayDrink() {
        System.out.println("Drink: " + name + ", Price: $" + price);
    }
}