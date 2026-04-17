
/*Write a program that counts number of characters, words, and lines in a file. Use
exceptions to check whether the file that is read exists or not.(No string buffering) */

import java.io.*;

class Find {
    public static void main(String args[]) {
        int charCount = 0, wordCount = 0, lineCount = 0;
        try {
            FileInputStream f = new FileInputStream(args[0]);
            int i;
            boolean inWord = false;

            while ((i = f.read()) != -1) {
                charCount++;

                if (i == '\n') {
                    lineCount++;
                }

                if (Character.isWhitespace(i)) {
                    inWord = false;
                } else if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            }
            f.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Number of characters: " + charCount);
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of lines: " + lineCount);
    }
}