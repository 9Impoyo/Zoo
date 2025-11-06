import Animals.*;
import Infrastructure.Enclosure;
import Staff.Veterinarian;
import Staff.Zookeeper;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЗООПАРКОМ ===\n");
        // Vertebrate vertebrate = new Vertebrate("Абстрактное", 1, 10.0); // ОШИБКА!

        System.out.println("1. СОЗДАНИЕ ЖИВОТНЫХ:");
        // Создаем конкретных животных
        Lion simba = new Lion("Симба", 5, 190.5, 25.0);
        Elephant dumbo = new Elephant("Дамбо", 10, 4500.0, 1.5);
        Snake kaa = new Snake("Каа", 3, 8.5, false, 3.2);

        System.out.println("- Создан: " + simba.getSpecies() + " " + simba.getName());
        System.out.println("- Создан: " + dumbo.getSpecies() + " " + dumbo.getName());
        System.out.println("- Создан: " + kaa.getSpecies() + " " + kaa.getName());

        System.out.println("\n2. ДЕМОНСТРАЦИЯ ПОЛИМОРФИЗМА - ЗВУКИ ЖИВОТНЫХ:");
        // Полиморфизм
        Animal[] animals = {simba, dumbo, kaa};

        for (Animal animal : animals) {
            animal.makeSound();  // Каждое животное издает свой уникальный звук
        }

        System.out.println("\n3. РАБОТА С ВОЛЬЕРАМИ:");
        // Создаем вольеры
        Enclosure bigCatsEnclosure = new Enclosure("Большие кошки");
        Enclosure reptilesEnclosure = new Enclosure("Рептилии");

        // Добавляем животных в вольеры
        bigCatsEnclosure.addAnimal(simba);
        reptilesEnclosure.addAnimal(kaa);

        // Пытаемся добавить слона в вольер для рептилий (не сработает логически)
        reptilesEnclosure.addAnimal(dumbo);

        System.out.println("\n4. СОЗДАНИЕ ПЕРСОНАЛА:");
        Veterinarian vet = new Veterinarian("Доктор Айболит", "VET-12345", 50000);
        Zookeeper keeper = new Zookeeper("Мария", 35000);

        System.out.println("- Ветеринар: " + vet.getName() + " (лицензия: " + vet.getLicense() + ")");
        System.out.println("- Смотритель: " + keeper.getName());

        System.out.println("\n5. ДЕМОНСТРАЦИЯ РАБОТЫ ПЕРСОНАЛА:");
        vet.work();
        keeper.work();

        System.out.println("\n6. ОСМОТР ЖИВОТНЫХ ВЕТЕРИНАРОМ:");
        // Полиморфизм
        vet.examineAnimal(simba);
        vet.examineAnimal(kaa);

        System.out.println("\n7. КОРМЛЕНИЕ ЖИВОТНЫХ СМОТРИТЕЛЕМ:");
        // Полиморфизм
        keeper.feedAnimalsInEnclosure(bigCatsEnclosure);

        System.out.println("\n8. ДОПОЛНИТЕЛЬНЫЕ ДЕМОНСТРАЦИИ:");
        // Демонстрация специфичных методов
        simba.roar();
        dumbo.sprayWater();
        kaa.shedSkin();

        // Демонстрация инкапсуляции через сеттеры с проверками
        System.out.println("\n9. ДЕМОНСТРАЦИЯ ИНКАПСУЛЯЦИИ:");
        simba.setAge(-5);  // Должно показать сообщение об ошибке
        simba.setAge(6);   // Корректное значение

        System.out.println("\n10. ИНФОРМАЦИЯ О ЖИВОТНЫХ:");
        System.out.println(simba.getName() + ": " + simba.getSpecies() +
                ", возраст: " + simba.getAge() +
                ", вес: " + simba.getWeight() + "кг");
        System.out.println(dumbo.getName() + ": " + dumbo.getSpecies() +
                ", возраст: " + dumbo.getAge() +
                ", вес: " + dumbo.getWeight() + "кг");
        System.out.println(kaa.getName() + ": " + kaa.getSpecies() +
                ", возраст: " + kaa.getAge() +
                ", ядовитая: " + kaa.isVenomous());

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}