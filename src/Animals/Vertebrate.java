package Animals;

// Абстрактный класс
// implements Animal -  реализует интерфейс Animal
public abstract class Vertebrate implements Animal {

    // Инкапсуляция
    private String name;
    private int age;
    private double weight;

    // Конструктор
    // Вызывается при создании нового класса
    public Vertebrate(String name, int age, double weight) {
        this.name = name;   // 'this' ссылается на текущий объект
        this.age = age;
        this.weight = weight;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    // Сеттеры
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Имя не может быть пустым!");
        }
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Возраст не может быть отрицательным!");
        }
    }

    public void setWeight(double weight) {
        if (weight > 0) {
            this.weight = weight;
        } else {
            System.out.println("Вес должен быть положительным!");
        }
    }

    // Общие методы для всех позвоночных
    public void sleep() {
        System.out.println(name + " спит...");
    }

    public void move() {
        System.out.println(name + " двигается...");
    }

    // Абстрактные методы - должны быть реализованы в дочерних классах
    public abstract String getSpecies();
}