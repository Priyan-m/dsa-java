package recall;

import java.util.Scanner;

public class SecondLargest {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.print("Enter the number of elements in an array ");
		n=scanner.nextInt();
		int arr[] = new int [n];
		for(int i =0; i<n ; i++) {
			arr[i] = scanner.nextInt();
		}
		int firstmax = Integer.MIN_VALUE;
		int secondmax = Integer.MIN_VALUE;
		for (int num :arr) {
		if(num>firstmax) {
			secondmax = firstmax;
			firstmax = num;
		}
		else if(num>secondmax && num!= firstmax) {
			secondmax = num;
		}
		}
		if(secondmax==Integer.MIN_VALUE) {
			System.out.println("No 2nd largest element is found in array");
		}
		else{
			System.out.println("Second largest element in array is "+ secondmax);
		}
		scanner.close();
	}

}
