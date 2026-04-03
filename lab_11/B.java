/*Write a program that illustrates interface inheritance. Interface A is extended by A1 and
A2. Interface A12 inherits from both A1 and A2.Each interface declares one constant
and one method. Class B implements A12.Instantiate B and invoke each of its methods.
Each method displays one of the constants. */


interface A {
    int a = 10;

    void showA();
}

interface A1 extends A {
    int a1 = 20;

    void showA1();
}

interface A2 extends A {
    int a2 = 30;

    void showA2();
}

interface A12 extends A1, A2 {
    int a12 = 40;

    void showA12();
}

public class B implements A12 {

    public void showA() {
        System.out.println("A constant: " + a);
    }

    public void showA1() {
        System.out.println("A1 constant: " + a1);
    }

    public void showA2() {
        System.out.println("A2 constant: " + a2);
    }

    public void showA12() {
        System.out.println("A12 constant: " + a12);
    }

    public static void main(String[] args) {
        B obj = new B();
        obj.showA();
        obj.showA1();
        obj.showA2();
        obj.showA12();
    }
}
