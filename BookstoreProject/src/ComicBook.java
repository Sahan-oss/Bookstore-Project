class ComicBook extends Book {
    private final String illustrator;

    public ComicBook(String title, String author, double price, String illustrator) {
        super(title, author, price);
        this.illustrator = illustrator;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Illustrator: " + illustrator);
    }
}