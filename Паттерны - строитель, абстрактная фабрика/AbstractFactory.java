package abstrc;
//интерфейс двери
interface Door {
    void order();
}

//интерфейс мастера 
interface DoorExpert {
    void getSkill();
}

//семейство 1: дерево

class WoodenDoor implements Door {
    @Override
    public void order() {
        System.out.println("Заказ деревянной двери");
    }
}

class Carpenter implements DoorExpert {
    @Override
    public void getSkill() {
        System.out.println("Плотник");
    }
}

//семейство 2: железо

class IronDoor implements Door {
    @Override
    public void order() {
        System.out.println("Заказ железной двери");
    }
}

class Welder implements DoorExpert {
    @Override
    public void getSkill() {
        System.out.println("Сварщик");
    }
}


//абстрактная фабрика, обязывает создавать пару связанных объектов
interface DoorFactory {
    Door makeDoor();
    DoorExpert makeExpert();
}

//конкретные фабрики
class WoodenDoorFactory implements DoorFactory {
    @Override
    public Door makeDoor() {
        return new WoodenDoor();
    }

    @Override
    public DoorExpert makeExpert() {
        return new Carpenter();
    }
}

class IronDoorFactory implements DoorFactory {
    @Override
    public Door makeDoor() {
        return new IronDoor();
    }

    @Override
    public DoorExpert makeExpert() {
        return new Welder();
    }
}

public class AbstractFactory {
    public static void main(String[] args) {
        //дерево
        DoorFactory woodFactory = new WoodenDoorFactory();
        Door door1 = woodFactory.makeDoor();
        DoorExpert expert1 = woodFactory.makeExpert();
        door1.order();      
        expert1.getSkill();         


        //железо
//        DoorFactory ironFactory = new IronDoorFactory();
//        Door door2 = ironFactory.makeDoor();
//        DoorExpert expert2 = ironFactory.makeExpert();
//        door2.order();      
//        expert2.getSkill();         
    }
}