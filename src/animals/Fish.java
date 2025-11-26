package animals;

public class Fish extends Animal {
    protected String waterType;

    public Fish() {}

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name) {
        super(name);
    }

    public void eat() {
        System.out.println("Fish eats.");
    }

    public void getVoice() {
        System.out.println("Fish is silent.");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }
}
