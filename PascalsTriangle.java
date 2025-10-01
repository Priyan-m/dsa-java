package recall; // Package name

import java.util.Scanner; // Import Scanner class for user input

public class PascalsTriangle { // Class definition
    public static void main(String args[]) { // Main method
        Scanner scanner = new Scanner(System.in); // Create a Scanner object to take user input

        // Prompt user for the number of rows in Pascal's Triangle
        System.out.println("Enter the number of rows:");
        int n = scanner.nextInt(); // Read user input and store it in variable 'n'
        scanner.close(); // Close the Scanner to prevent memory leaks

        // Outer loop to iterate through each row (i represents the row index)
        for (int i = 0; i < n; i++) {  

            // Inner loop for printing spaces before numbers (to center the triangle)
            for (int j = 0; j <= n - i - 1; j++) {  
                System.out.print(" "); // Print spaces to align numbers correctly
            }

            int num = 1; // Initialize the first number in each row to 1

            // Inner loop to print numbers in the Pascal’s Triangle row
            for (int j = 0; j <= i; j++) {  
                System.out.print(num + " "); // Print the current number followed by a space

                // Calculate the next number using the Pascal’s Triangle formula:
                // num = num * (row_number - column_number) / (column_number + 1)
                num = num * (i - j) / (j + 1);
            }

            System.out.println(); // Move to the next line after printing a row
        }
    }
}