package recall;
import java.util.Scanner;
public class SortedArray {

	public static void main(String args[]) {
	        Scanner scanner = new Scanner(System.in);
	        
	        // Take user input for the number of rows
	        System.out.print("Enter the number of rows: ");
	        int row = scanner.nextInt();
	        
	        // Take user input for the number of columns
	        System.out.print("Enter the number of columns: ");
	        int col = scanner.nextInt();
	        
	        // Declare a 2D array (original matrix)
	        int matrix[][] = new int[row][col];
	        
	        // Declare another 2D array for the transposed matrix (size col x row)
	        int transpose[][] = new int[col][row]; 
	        
	        // Input matrix elements from the user
	        System.out.println("Enter matrix elements:");
	        for (int i = 0; i < row; i++) { 
	            for (int j = 0; j < col; j++) { 
	                matrix[i][j] = scanner.nextInt(); // Store user input in the matrix
	            }
	        }

	        // Transpose logic: Swap (i, j) -> (j, i)
	        for (int i = 0; i < row; i++) { 
	            for (int j = 0; j < col; j++) { 
	                transpose[j][i] = matrix[i][j]; // Assign values to transposed matrix
	            }
	        }

	        // Display the transposed matrix
	        System.out.println("Transposed Matrix:");
	        for (int i = 0; i < col; i++) {  // Iterate over columns (was incorrectly using 'row')
	            for (int j = 0; j < row; j++) {  // Iterate over rows
	                System.out.print(transpose[i][j] + " "); 
	            }
	            System.out.println(); // Move to the next line after printing a row
	        }

	        scanner.close(); // Close the scanner to prevent resource leaks
	    }
	}

