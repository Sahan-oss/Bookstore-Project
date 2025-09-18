class Player {
    private final String name;
    private final int score;

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public void displayPlayer() {
        System.out.println("Player: " + name + ", Score: " + score);
    }
}
