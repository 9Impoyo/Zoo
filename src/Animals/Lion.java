package Animals;

public class Lion extends Vertebrate {

    private double maneSize;

    public Lion(String name, int age, double weight, double maneSize) {
        super(name, age, weight);  // Вызов конструктора родителя
        this.maneSize = maneSize;
    }

    // Полиморфизм
    @Override
    public void makeSound() {
        System.out.println(getName() + " рычит: Ррррр!");
    }


    @Override
    public void feed() {
        System.out.println(getName() + " ест мясо");
    }

    // Реализация абстрактного метода
    @Override
    public String getSpecies() {
        return "Лев";
    }

    // Специфичный метод для львов
    public void roar() {
        System.out.println(getName() + " громко рычит!");
    }

    // Геттер и сеттер
    public double getManeSize() {
        return maneSize;
    }

    public void setManeSize(double maneSize) {
        this.maneSize = maneSize;
    }
}