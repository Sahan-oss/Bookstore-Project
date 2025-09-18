public class Main {
    public static void main(String[] args) {
        System.out.println("=== Bookstore System ===");
        Book b1 = new Book("Java Basics", "John Doe", 29.99);
        b1.displayDetails();

        TextBook tb1 = new TextBook("Physics", "Albert Einstein", 49.99, "Science");
        tb1.displayDetails();

        ComicBook cb1 = new ComicBook("Spider-Man", "Stan Lee", 19.99, "Steve Ditko");
        cb1.displayDetails();

        System.out.println("\n=== Vending Machine ===");
        Drink d1 = new Drink("Coke", 1.5);
        d1.displayDrink();

        System.out.println("\n=== Zoo System ===");
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Kitty");
        dog.makeSound();
        cat.makeSound();

        System.out.println("\n=== Student Records ===");
        Student s1 = new Student();
        s1.setName("Alice");
        s1.setRollNumber(101);
        s1.displayStudent();

        System.out.println("\n=== Taxi Service ===");
        Driver dr1 = new Driver("Tom", "XYZ123", 7);
        dr1.displayDriver();

        System.out.println("\n=== Shopping Cart ===");
        Item shirt = new ClothingItem(25.0);
        Item apple = new GroceryItem(2.5);
        System.out.println("Clothing Item Price: $" + shirt.getPrice());
        System.out.println("Grocery Item Price: $" + apple.getPrice());

        System.out.println("\n=== Online Course ===");
        Course.displayPlatform();
        Course c1 = new Course("Java Programming", 6);
        c1.displayCourse();

        System.out.println("\n=== Game Players ===");
        Player[] players = new Player[3];
        players[0] = new Player("Mike", 150);
        players[1] = new Player("Sara", 200);
        players[2] = new Player("Leo", 180);

        for (Player p : players) {
            p.displayPlayer();
        }
    }
}
