import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Stores the user's choice whether to repeat or terminate the program
        char choice;
        // Repeats the entire program if the user chooses Y
        do {
        // Creates a 3x3 array to store the nine numbers
        int[][] num = new int[3][3];

         // Creates arrays to store the sum of each row and column
        int[] rowSum = new int[3];
        int[] colSum = new int[3];

        int diagonal1 = 0;
        int diagonal2 = 0;

        System.out.println("Enter 9 numbers:");
          for (int rw = 0; rw < 3; rw++) {
          for (int cl = 0; cl < 3; cl++) {
                    System.out.print("["+ rw +"]["+cl+"]: ");
                    num[rw][cl] = scanner.nextInt();
                }
            }
        System.out.println("\n\t\t\t\t\t\tRow Sum");
        for (int rw = 0; rw < 3; rw++) {
         for (int cl = 0; cl < 3; cl++) {
       
        System.out.print("\t" + num[rw][cl] + "\t ");
        
        // Adds the current number to its corresponding row sum and col
        rowSum[rw] += num[rw][cl];
        colSum[cl] += num[rw][cl];
                }
        // Displays the total sum of the current row
        System.out.println(rowSum[rw]);
            }
            System.out.print("\nColumn Sum:\t");

            // Displays the total sum of each column
            for (int cl = 0; cl < 3; cl++) {
                System.out.print(colSum[cl] + "\t");
            }
            // Calculates the two diagonal sums
            for (int i = 0; i < 3; i++) {
                diagonal1 += num[i][i];
                diagonal2 += num[i][2 - i];
            }
            System.out.println("\nDiagonal Sum 1: " + diagonal1);
            System.out.println("Diagonal Sum 2: " + diagonal2);

            // Asks the user whether they want to run the program again
            do {

            System.out.print("\nTry Again [y/n]: ");
            choice = scanner.next().charAt(0);

            //checks if the input is valid
            if (choice != 'y' && choice != 'Y' &&
                    choice != 'n' && choice != 'N') {

            System.out.println("Invalid input! Please enter Y or N.");
                }
            // Repeats if the input is not Y or N
            } while (choice != 'y' && choice != 'Y' &&
                 choice != 'n' && choice != 'N');

        } while (choice == 'y' || choice == 'Y');
                      
        scanner.close();
    }
}
