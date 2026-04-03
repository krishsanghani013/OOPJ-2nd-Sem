/*Write a program to create a custom exception named AgeException, get the age of
the user from command prompt (terminal) and if age is less than 18 it should throw
AgeException, also handle this exception in main method. */

class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

class ExceptionAge {
    public static void main(String[] args) {
        int age = 17; // Example age, you can get this from user input

        try {
            if (age < 18) {
                throw new AgeException("Error: Age must be at least 18.");
            }
            System.out.println("Age is valid: " + age);
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}

class ExceptioAge {
    public static void main(String[] args) {
        int age = 17;

        try {
            if (age < 18) {
                throw new AgeException("Error: Age must be at least 18.");
            }
            System.out.println("Age is valid: " + age);
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}