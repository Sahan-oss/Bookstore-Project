class Dog extends Animal {
    public Dog(String name) {
        super(name, "Bark");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Bark");
    }
}
