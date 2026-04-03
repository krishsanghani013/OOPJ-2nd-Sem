
import java.util.Scanner;

class VowelCounter {

    int aCount = 0;
    int eCount = 0;
    int iCount = 0;
    int oCount = 0;
    int uCount = 0;

    void countVowels(String sente) {
        sente = sente.toLowerCase();

        for (int i = 0; i < sente.length(); i++) {
            char ch = sente.charAt(i);

            if (ch == 'a') {
                aCount++;
            } else if (ch == 'e') {
                eCount++;
            } else if (ch == 'i') {
                iCount++;
            } else if (ch == 'o') {
                oCount++;
            } else if (ch == 'u') {
                uCount++;
            }
        }
    }

    void displayTotal() {
        System.out.println("Total Vowel Count:");
        System.out.println("A: " + aCount);
        System.out.println("E: " + eCount);
        System.out.println("I: " + iCount);
        System.out.println("O: " + oCount);
        System.out.println("U: " + uCount);
    }
}

public class VowelCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VowelCounter vc = new VowelCounter();

        String input;

        while (true) {
            System.out.print("Enter a sente (type 'quit' to stop): ");
            input = sc.nextLine();

            if (input.equalsIgnoreCase("quit")) {
                break;
            }

            vc.countVowels(input);
        }

        vc.displayTotal();
    }
}
