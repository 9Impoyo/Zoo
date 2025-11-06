package Animals;

public class Elephant extends Vertebrate {

    private double tuskLength;

    public Elephant(String name, int age, double weight, double tuskLength) {
        super(name, age, weight);
        this.tuskLength = tuskLength;
    }

    // Полиморфизм
    @Override
    public void makeSound() {
        System.out.println(getName() + " трубит: Туууу!");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " ест фрукты и овощи");
    }

    @Override
    public String getSpecies() {
        return "Слон";
    }

    // Специфичный метод для слонов
    public void sprayWater() {
        System.out.println(getName() + " брызгается водой из хобота!");
    }

    public double getTuskLength() {
        return tuskLength;
    }

    public void setTuskLength(double tuskLength) {
        this.tuskLength = tuskLength;
    }
}