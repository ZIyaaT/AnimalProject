package animals;

public class Blowfish extends Fish implements AnimalBehaviour {
    protected boolean poisonous;

    public Blowfish() {}

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Blowfish sleeps.");
    }

    public void move() {
        System.out.println("Blowfish swims.");
    }

    public void inflate() {
        System.out.println("Blowfish inflates.");
    }
}
