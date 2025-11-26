package animals;

public class Pigeon extends Bird implements AnimalBehaviour {
    protected String species;

    public Pigeon() {}

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name) {
        super(name);
    }

    public void sleep() {
        System.out.println("Pigeon sleeps.");
    }

    public void move() {
        System.out.println("Pigeon flies.");
    }

    public void coo() {
        System.out.println("Pigeon coos.");
    }
}
