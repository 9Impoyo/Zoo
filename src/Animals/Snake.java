package Animals;

// Snake наследуется от Reptile, который наследуется от Vertebrate
public class Snake extends Reptile {

    private double length;

    public Snake(String name, int age, double weight, boolean isVenomous, double length) {
        super(name, age, weight, isVenomous);
        this.length = length;
    }

    // Полиморфизм
    @Override
    public void makeSound() {
        System.out.println(getName() + " шипит: Шшшшш!");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " ест грызунов");
    }

    @Override
    public String getSpecies() {
        return "Змея";
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }
}