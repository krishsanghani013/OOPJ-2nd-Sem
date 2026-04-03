import java.util.Scanner;

class Student {
    String id_no;
    int no_of_subjects_registered;
    String[] subject_code;
    int[] subject_credits;
    double[] grade_obtained;
    double spi;

    Student(String id_no, int no_of_subjects_registered, String[] subject_code, int[] subject_credits,
            double[] grade_obtained) {
        this.id_no = id_no;
        this.no_of_subjects_registered = no_of_subjects_registered;
        this.subject_code = subject_code;
        this.subject_credits = subject_credits;
        this.grade_obtained = grade_obtained;
        this.spi = 0;
    }

    void calculate_spi() {
        double totalCredits = 0;
        double weightedGrades = 0;
        for (int i = 0; i < no_of_subjects_registered; i++) {
            totalCredits += subject_credits[i];
            weightedGrades += grade_obtained[i] * subject_credits[i];
        }
        if (totalCredits > 0) {
            spi = weightedGrades / totalCredits;
        }
    }

    void showDetails() {
        System.out.println("Student Id : " + id_no);
        System.out.println("Subjects registered : " + no_of_subjects_registered);
        for (int i = 0; i < no_of_subjects_registered; i++) {
            System.out.println(
                    "  " + subject_code[i] + " (Credit " + subject_credits[i] + ") Grade " + grade_obtained[i]);
        }
        System.out.printf("SPI : %.2f\n", spi);
        System.out.println("--------------------");
    }
}

class StudentRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int studentCount = sc.nextInt();

        Student[] students = new Student[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.println("Student " + (i + 1) + " details:");
            System.out.println("Enter student id:");
            String id = sc.next();

            System.out.println("How many subjects registered?");
            int subjectCount = sc.nextInt();

            String[] codes = new String[subjectCount];
            int[] credits = new int[subjectCount];
            double[] grades = new double[subjectCount];

            for (int j = 0; j < subjectCount; j++) {
                System.out.println("Enter code for subject " + (j + 1) + ":");
                codes[j] = sc.next();
                System.out.println("Enter credit for " + codes[j] + ":");
                credits[j] = sc.nextInt();
                System.out.println("Enter grade points for " + codes[j] + " (use numeric scale):");
                grades[j] = sc.nextDouble();
            }

            Student student = new Student(id, subjectCount, codes, credits, grades);
            student.calculate_spi();
            students[i] = student;
        }

        System.out.println("\nAll students summary:");
        for (Student stu : students) {
            stu.showDetails();
        }

        sc.close();
    }
}
