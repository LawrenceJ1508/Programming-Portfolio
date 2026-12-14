import java.util.Scanner;
public class StudentGradeMethod {}
public static double getAverage(double grl, double gr2, double gr3) {
    return (grl + gr2 + gr3) / 3;
}
public static String getRemarks(double average) {
    if (average >= 80) {
        return "Pased";
    } else if (average >= 60) {
        return "Failed";
    } else {
        return "Failed";}
    }

    public static void getEquivalent(double average, char choice) {
        switch (choice) {
            case 'L':
            case 'l':
                if (average >= 90) {
                    System.out.println("A");
                } else if (average >= 83) {
                    System.out.println("B");
                } else if (average >= 75) {
                    System.out.println("C");
                } else if (average >= 60) {
                    System.out.println("D");
                } else if (average < 60) {
                    System.out.println("F");
                    
                }
                break;
            case 'N':
            case 'n':
                if (average >= 96) {
                    System.out.println("4.00");
                } else if (average >= 90) {
                    System.out.println("3.50");
                } else if (average >= 84) {
                    System.out.println("3.00");
                } else if (average >= 77) {
                    System.out.println("2.50");
                } else if (average >= 70) {
                    System.out.println("2.00");
                } else if (average < 69) {
                    System.out.println("1.00");
                
                }
                break;

                default:
                    System.out.println("No Match!!!");
                break;}
    }
      
       public static void studinfo(String studentNumber, String studentName, String course, String yearLevel) {
       System.out.println("Student Details: "+ studentNumber +  " " + course + " " + yearLevel);
       System.out.println("Full Name: " + studentName);
       }
    

    public static void displayResults(double grl, double gr2, double gr3, char choice) {
        double average = getAverage(grl, gr2, gr3);
        String remarks = getRemarks(average);
        System.out.printf("Average is:\t %.2f\n", average);
        System.out.println("Remarks   : \t" + remarks);
        if (choice == 'L' || choice == 'l') {
            System.out.print("Letter Grade: \t");
            getEquivalent(average, choice);
        } else if (choice == 'N' || choice == 'n') {
            System.out.print("Numeric Grade: \t");
            getEquivalent(average, choice);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("-------------------------------");
        System.out.print("Student Number: ");
        String studentNumber = scanner.nextLine();
        System.out.print("Student Name: ");
        String studentName = scanner.nextLine();
        System.out.print("Course: ");
        String course = scanner.nextLine();
        System.out.print("Year Level: ");
        String yearLevel = scanner.nextLine();
        System.out.println("--------------------------------"); 
        System.out.print("Enter grade 1: ");
        double grl = scanner.nextDouble();  
        System.out.print("Enter grade 2: ");
        double gr2 = scanner.nextDouble();
        System.out.print("Enter grade 3: ");
        double gr3 = scanner.nextDouble(); 
        System.out.println("-------------------------------");
        System.out.print("Display letter grade or numeric grade? (L/N): ");
        char choice = scanner.next().charAt(0);
        System.out.println();
        System.out.println("-------------------------------");
        studinfo(studentNumber, studentName, course, yearLevel);
        System.out.println("-------------------------------");
        displayResults(grl, gr2, gr3, choice);
        System.out.println("-------------------------------");
        scanner.close();}

