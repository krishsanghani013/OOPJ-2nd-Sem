/*The Transport interface declares a deliver () method. The abstract class Animal is the
super class of the Tiger, Camel, Deer and Donkey classes. The Transport interface is
implemented by the Camel and Donkey classes. Write a test program that initialize an
array of four Animal objects. If the object implements the Transport interface, the
deliver () method is invoked. */

public interface Transport {

    void deliver();
}

abstract class Animal {
    abstract void displayName();
}

class Tiger extends Animal {
    void displayName() {
        System.out.println("Display");
    }
}

class Camel extends Animal implements Transport {

    public void deliver() {
        System.out.println("Camel delivers goods.");
    }

    void displayName() {
        System.out.println("Display");
    }
}

class Deer extends Animal {
    void displayName() {
        System.out.println("Display");
    }
}

class Donkey extends Animal implements Transport {

    public void deliver() {
        System.out.println("Donkey delivers goods.");
    }

    void displayName() {
        System.out.println("Display");
    }
}

class TransportTest {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];
        animals[0] = new Tiger();
        animals[1] = new Camel();
        animals[2] = new Deer();
        animals[3] = new Donkey();

        // animals[0].deliver();
        // animals[1].deliver();
        // animals[2].deliver();
        // animals[3].deliver();

        for (int i = 0; i < animals.length; i++) {
            animals[i].displayName();

            if (animals[i] instanceof Transport) {
                ((Transport) animals[i]).deliver();
            }
        }
    }
}
