import java.util.Scanner;

class Student {

    String name;
    int roll_no;
    double SPI;
    String course;

    void getter() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll_no);
        System.out.println("SPI: " + SPI);
        System.out.println("Course: " + course);
        System.out.println();
    }

    void setter() {
        Scanner sc = new Scanner(System.in);   

        System.out.println("Enter Name:");
        name = sc.nextLine();

        System.out.println("Enter Roll No:");
        roll_no = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter SPI:");

        SPI = sc.nextFloat();   
        sc.nextLine();

        System.out.println("Enter Course:");
        course = sc.nextLine();
        
        sc.close();
    }
}

public class StudentClass {

    public static void main(String[] args) {
        Student[] S= new Student[3];

        for (int i = 0; i < 3; i++) {
            S[i] = new Student();
            System.out.println("Enter details of Student " + (i + 1) + ":");
            S[i].setter();
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < 3; i++) {
            S[i].getter();
        }
    }
}
