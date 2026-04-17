/*Write an application that reads a file and counts the number of occurrences of digit 5.
Supply the file name as a command-line argument.*/

import java.io.*;

class Digit5 {
    public static void main(String args[]) {
        int count = 0;
        try {
            FileInputStream f = new FileInputStream(args[0]);
            int i;
            while ((i = f.read()) != -1) {
                if (i == '5')
                    count++;
            }
            f.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Number of occurrences of digit 5: " + count);
    }
}