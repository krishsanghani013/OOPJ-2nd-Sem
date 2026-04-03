import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void work() {
        System.out.println(name + " is doing general employee work.");
    }

    double getSalary() {
        return salary;
    }
}

class HRManager extends Employee {
    HRManager(String name, double salary) {
        super(name, salary);
    }

    @Override
    void work() {
        System.out.println(name + " is handling HR duties today.");
    }

    void addEmployee(String newEmployee) {
        System.out.println(name + " added " + newEmployee + " to the department.");
    }
}

class HRManagerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter HR manager name:");
        String managerName = sc.nextLine();

        System.out.println("Enter HR manager salary:");
        double managerSalary = sc.nextDouble();
        sc.nextLine();

        HRManager hr = new HRManager(managerName, managerSalary);
        hr.work();

        System.out.println("Enter name of the employee to add to the team:");
        String newEmployee = sc.nextLine();
        hr.addEmployee(newEmployee);

        System.out.println("Current salary of " + managerName + " is " + hr.getSalary());
        sc.close();
    }
}
