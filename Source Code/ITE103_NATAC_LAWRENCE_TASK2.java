import java.util.Scanner;

public class ThreeDimm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  names and the 3D array for sections, students, and subjects.
        String[] subjects = {"Java", "Database", "Networking"};
        double[][][] grades = new double[1][3][3];

        for (int section = 0; section < grades.length; section++) {
            System.out.println("\nSECTION " + (section + 1));

            for (int student = 0; student < grades[section].length; student++) {
                System.out.println("\nStudent " + (student + 1));

                for (int subject = 0; subject < grades[section][student].length; subject++) {
                    System.out.print(subjects[subject] + " grade: ");
                    grades[section][student][subject] = scanner.nextDouble();
                }
            }
        }

        // Display each students grades and calculate student and section averages
        System.out.println("\n========== STUDENT GRADE REPORT ==========");

        for (int section = 0; section < grades.length; section++) {
            double sectionTotal = 0;

            System.out.println("\nSECTION " + (section + 1));
            System.out.println("--------------------------------");

            for (int student = 0; student < grades[section].length; student++) {
                double studentTotal = 0;

                System.out.println("\nStudent " + (student + 1));

                for (int subject = 0; subject < grades[section][student].length; subject++) {
                    double grade = grades[section][student][subject];

                    System.out.printf("%s: %.0f%n", subjects[subject],  grade);

                    studentTotal += grade;
                    sectionTotal += grade;
                }

                double studentAverage = studentTotal / subjects.length;
                System.out.printf("Student Average: %.2f%n", studentAverage);
            }

            double sectionAverage = sectionTotal / (grades[section].length * subjects.length);

            System.out.printf("Section Average: %.2f%n", sectionAverage);
        }

        scanner.close();
    }
}
