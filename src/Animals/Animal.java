package Animals;

public interface Animal {

    // В интерфейсах методы public и abstract (можно не писать)
    void makeSound();    // Издать звук
    void feed();         // Покормить животное

    default void breathe() {
        System.out.println("Дышит...");
    }
}