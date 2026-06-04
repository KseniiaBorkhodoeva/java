
// 1. ПРОДУКТ (Product)
class Pizza {
    String size;
    String cheese;
    boolean pepperoni;

    // Приватный конструктор, принимает конкретного строителя
    Pizza(ConcretePizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
    }

    @Override
    public String toString() {
        return "Pizza{" + size + ", " + cheese + ", " + pepperoni + "}";
    }
}


// 2. ИНТЕРФЕЙС СТРОИТЕЛЯ (Builder)
interface PizzaBuilder {
    PizzaBuilder setSize(String size);
    PizzaBuilder setCheese(String cheese);
    PizzaBuilder addPepperoni();
    Pizza build();
}


// 3. КОНКРЕТНЫЙ СТРОИТЕЛЬ (ConcreteBuilder)
class ConcretePizzaBuilder implements PizzaBuilder {
    String size;
    String cheese;
    boolean pepperoni;

    public PizzaBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    public PizzaBuilder setCheese(String cheese) {
        this.cheese = cheese;
        return this;
    }

    public PizzaBuilder addPepperoni() {
        this.pepperoni = true;
        return this;
    }

    public Pizza build() {
        return new Pizza(this);
    }
}


// 4. ДИРЕКТОР (Director)
class PizzaDirector {
    private PizzaBuilder builder;

    public PizzaDirector(PizzaBuilder builder) {
        this.builder = builder;
    }

    public Pizza makeMargherita() {
        return builder.setSize("medium")
                .setCheese("mozzarella")
                .build();
    }

    public Pizza makePepperoni() {
        return builder.setSize("large")
                .setCheese("parmesan")
                .addPepperoni()
                .build();
    }
}


// 5. КЛИЕНТ (Client)
public class Main2 {
    public static void main(String[] args) {

        PizzaBuilder builder = new ConcretePizzaBuilder();
        PizzaDirector director = new PizzaDirector(builder);

        // Через директора
        Pizza m = director.makeMargherita();
        Pizza p = director.makePepperoni();
        System.out.println(m);
        System.out.println(p);

        // Без директора — напрямую строитель
        Pizza custom = new ConcretePizzaBuilder()
                .setSize("family")
                .setCheese("feta")
                .addPepperoni()
                .build();
        System.out.println("Custom: " + custom);
    }
}