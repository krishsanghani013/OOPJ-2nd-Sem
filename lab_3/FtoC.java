import java.util.Scanner;

class FtoC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Fahrenheit to Celsius");

        double Fahrenheit;
        System.out.println("Enter Fahrenheit Tempature:");
        Fahrenheit = sc.nextDouble();

        System.out.println("Enter Celsius Tempature");
        double Celsius = sc.nextDouble();

        System.out.println("Enter Your Coversion:");
        char Type = sc.next().charAt(0);

        if (Type == 'C') {
            System.out.println("Tempature in Celsius= " + ((Fahrenheit - 32) * 5 / 9));
        } else if (Type == 'F') {
            System.out.println("Tempature in Fahrenheit= " + ((Celsius * 9 / 5) + 32));
        }
        else {
            System.out.println("NOT VALID!!");
        }
        sc.close();
    }
}