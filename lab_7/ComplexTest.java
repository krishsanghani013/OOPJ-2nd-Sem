/*Define class for Complex number with real and imaginary as data members. Create its
constructor, overload the constructors. Also define addition method to add two
complex objects.*/

class Complex {
    double real;
    double imaginary;

    // Parameterized constructor
    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Method to add two complex numbers
    public Complex add(Complex other) {
        double newReal = this.real + other.real;
        double newImaginary = this.imaginary + other.imaginary;
        return new Complex(newReal, newImaginary);
    }

    // Method to display the complex number
    public String toString() {
        return String.format("%.2f + %.2fi", real, imaginary);
    }
}

public class ComplexTest {
    public static void main(String[] args) {
        Complex c1 = new Complex(2.5, 3.5);
        Complex c2 = new Complex(1.5, 4.5);

        Complex sum = c1.add(c2);

        System.out.println("Complex Number 1: " + c1);
        System.out.println("Complex Number 2: " + c2);
        System.out.println("Sum of Complex Numbers: " + sum);
    }
}