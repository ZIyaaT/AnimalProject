package animals;

public class Mammal extends Animal {

    public Mammal() {}

    public Mammal(String name, int age, double weight) {
        super(name, age, weight);
    }

    public Mammal(String name) {
        super(name);
    }

    public void eat() {
        System.out.println("Mammal eats.");
    }

    public void getVoice() {
        System.out.println("Mammal makes a sound.");
    }
}
