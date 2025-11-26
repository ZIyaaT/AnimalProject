package animals;

public class Dog extends Mammal implements AnimalBehaviour {

    public Dog() {}

    public Dog(String name, int age, double weight) {
        super(name, age, weight);
    }

    public Dog(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Dog sleeps.");
    }

    public void move() {
        System.out.println("Dog runs.");
    }

    public void bark() {
        System.out.println("Dog barks.");
    }
}
