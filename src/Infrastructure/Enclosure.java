package Infrastructure;

import Animals.Animal;
import java.util.ArrayList;
import java.util.List;

public class Enclosure {

    // Инкапсуляция
    private List<Animal> animals;
    private String name;

    public Enclosure(String name) {
        this.name = name;
        this.animals = new ArrayList<>();  // Инициализация списка
    }

    // Метод для добавления животного
    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
            System.out.println(animal + " добавлен в вольер " + name);
        }
    }

    // Метод для удаления животного
    public void removeAnimal(Animal animal) {
        if (animals.remove(animal)) {
            System.out.println(animal + " удален из вольера " + name);
        } else {
            System.out.println("Животное не найдено в вольере " + name);
        }
    }

    // Геттер для списка животных
    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);  // Возвращаем копию списка
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Метод для демонстрации всех животных в вольере
    public void displayAnimals() {
        System.out.println("Вольер " + name + " содержит:");
        for (Animal animal : animals) {
            System.out.println("- " + animal);
        }
    }
}