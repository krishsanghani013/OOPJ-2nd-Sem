/*Write a program to replace all "Good Morning" by "Good Night" from a file1, and output is written
to file2 file and display the no. of replacement.(make files 1 and 2)*/

import java.io.*;

class Word1and2 {
    public static void main(String args[]) {
        int count = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader("file1.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("file2.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                if (line.contains("Good Morning")) {
                    line = line.replace("Good Morning", "Good Night");
                    count++;
                }

                bw.write(line);
                bw.newLine();
            }

            br.close();
            bw.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Number of replacements: " + count);
    }
}