package Staff;

import Animals.Animal;
import Infrastructure.Enclosure;

// Реализует интерфейс Staff
public class Veterinarian implements Staff {

    // Инкапсуляция
    private String name;
    private String license;  // Лицензия
    private double salary;

    public Veterinarian(String name, String license, double salary) {
        this.name = name;
        this.license = license;
        this.salary = salary;
    }

    // Реализация методов интерфейса Staff
    @Override
    public void work() {
        System.out.println("Ветеринар " + name + " осматривает животных");
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println("Ветеринар " + name + " помогает чистить вольер " + enclosure.getName());
    }

    // Специфичный метод ветеринара - демонстрирует полиморфизм
    public void examineAnimal(Animal animal) {
        System.out.println("Ветеринар " + name + " осматривает " + animal);
        // Полиморфизм
        animal.makeSound();  // Каждое животное издает свой звук
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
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