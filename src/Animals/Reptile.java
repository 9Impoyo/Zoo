package Animals;

// Наследование: Reptile наследуется от Vertebrate
// extends - наследование от класса
public abstract class Reptile extends Vertebrate {

    private boolean isVenomous;

    // Конструктор вызывает конструктор родительского класса через super
    public Reptile(String name, int age, double weight, boolean isVenomous) {
        super(name, age, weight);  // super() вызывает конструктор родителя
        this.isVenomous = isVenomous;
    }

    // Геттер для нового поля
    public boolean isVenomous() {
        return isVenomous;
    }

    public void setVenomous(boolean venomous) {
        isVenomous = venomous;
    }

    // Реализация абстрактного метода из Vertebrate
    // @Override - аннотация, указывает что метод переопределяет родительский
    @Override
    public String getSpecies() {
        return "Рептилия";
    }

    // Специфичный метод для рептилий
    public void shedSkin() {
        System.out.println(getName() + " сбрасывает кожу...");
    }
}