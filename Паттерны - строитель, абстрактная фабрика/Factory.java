package factory;

//интерфейс двери
interface Door {
    void order();
}

//конкретные реализации 
class WoodenDoor implements Door {
    @Override
    public void order() {
        System.out.println("Заказ деревянной двери");
    }
}

class IronDoor implements Door {
    @Override
    public void order() {
        System.out.println("Заказ железной двери");
    }
}

//простая фабрика, отвечает за создание одного объекта на основе параметра
class DoorFactory {
    public static Door createDoor(String type) {
        if ("wood".equals(type)) {
            return new WoodenDoor();
        } else if ("iron".equals(type)) {
            return new IronDoor();
        }
        throw new IllegalArgumentException("Неизвестный тип двери: " + type);
    }
}

//клиентский код
public class Factory {
    public static void main(String[] args) {
        //клиент не использует new, он обращается к фабрике
        Door door1 = DoorFactory.createDoor("wood");
        door1.order();

        Door door2 = DoorFactory.createDoor("iron");
        door2.order();
    }
}