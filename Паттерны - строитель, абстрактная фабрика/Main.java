// Продукт — то, что строим
class Burger {
    String bun;      // булочка
    String patty;    // котлета
    String cheese;   // сыр

    // Приватный конструктор
    private Burger(Builder builder) {
        this.bun = builder.bun;
        this.patty = builder.patty;
        this.cheese = builder.cheese;
    }

    // Внутренний класс-строитель
    static class Builder {
        String bun;
        String patty;
        String cheese;

        Builder setBun(String bun) {
            this.bun = bun;
            return this; // это позволяет писать цепочку: builder.setBun(...).setPatty(...)
        }

        Builder setPatty(String patty) {
            this.patty = patty;
            return this;
        }

        Builder setCheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        Burger build() {
            return new Burger(this); // создаём бургер из настроек строителя
        }
    }
}

// КАК ЭТО ИСПОЛЬЗОВАТЬ:
public class Main {
    public static void main(String[] args) {
        Burger myBurger = new Burger.Builder().setBun("кунжутная").setPatty("говяжья").setCheese("чеддер").build();

        // теперь myBurger содержит то, что мы по шагам собрали
        System.out.println("Булочка: " + myBurger.bun);
        System.out.println("Котлета: " + myBurger.patty);
        System.out.println("Сыр: " + myBurger.cheese);
    }
}