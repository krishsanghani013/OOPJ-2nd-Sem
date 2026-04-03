/*Write a program in java if number is less than 10 and greater than 50, it generate the exception out of range. Else it displays the square of number. */

public class RangeException extends Exception {
    public RangeException(String message) {
        super(message);
    }
}

class RangeExceptionTest {
    public static void main(String[] args) {
        int number = 5;

        try {
            if (number < 10 || number > 50) {
                throw new RangeException("Error: Number is out of range. It must be between 10 and 50.");
            }
            System.out.println("Square of the number: " + (number * number));
        } catch (RangeException e) {
            System.out.println(e.getMessage());
        }
    }
}