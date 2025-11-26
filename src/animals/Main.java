package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Max", 5, 20),
                new Pigeon("Sky", 2, 1, "Grey", "City Pigeon"),
                new Blowfish("Puffy", 1, 0.5, "Saltwater", true)
        };

        for (Animal a : animals) {
            a.move();
        }

        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }

        AnimalBehaviour[] behaviors = {
                new Dog("Tommy"),
                new Pigeon("Blue"),
                new Blowfish("Spiky")
        };

        for (AnimalBehaviour b : behaviors) {
            b.sleep();
        }
    }
}
