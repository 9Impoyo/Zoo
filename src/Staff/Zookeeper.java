package Staff;

import Animals.Animal;
import Infrastructure.Enclosure;
import java.util.List;

public class Zookeeper implements Staff {

    private String name;
    private double salary;

    public Zookeeper(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public void work() {
        System.out.println("Смотритель " + name + " кормит животных и убирает вольеры");
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println("Смотритель " + name + " чистит вольер " + enclosure.getName());
        // Временно перемещаем животных
        List<Animal> animals = enclosure.getAnimals();
        System.out.println("Временно перемещено " + animals.size() + " животных");
    }

    // Специфичный метод смотрителя - демонстрирует полиморфизм
    public void feedAnimalsInEnclosure(Enclosure enclosure) {
        System.out.println("Смотритель " + name + " кормит животных в вольере " + enclosure.getName());

        List<Animal> animals = enclosure.getAnimals();
        // Полиморфизм
        for (Animal animal : animals) {
            animal.feed();  // Каждое животное ест свою еду
        }
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        }
    }
}