import java.util.Scanner;

class House {
    private String address;
    private int numberOfRooms;
    private double area;

    public void set(String address, int numberOfRooms, double area) {
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.area = area;
    }

    public void get() {
        System.out.println("House Address: " + address);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Area: " + area + " square meters");
    }

    public double calculatePrice(double pricePerSquareMeter) {
        return area * pricePerSquareMeter;
    }

    public void displayHouseDetails() {
        System.out.println("House Address: " + address);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Area: " + area + " square meters");
    }
}

public class HouseManage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        House house = new House();

        System.out.print("Enter House Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Number of Rooms: ");
        int rooms = sc.nextInt();

        System.out.print("Enter Area of the House (in square meters): ");
        double area = sc.nextDouble();

        house.set(address, rooms, area);

        house.get();

        System.out.print("Enter Price per Square Meter: ");
        double pricePerSquareMeter = sc.nextDouble();

        double price = house.calculatePrice(pricePerSquareMeter);
        System.out.println("Price of the House: " + price);

        sc.close();
    }
}