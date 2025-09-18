class Cat extends Animal {
    public Cat(String name) {
        super(name, "Meow");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow");
    }
}