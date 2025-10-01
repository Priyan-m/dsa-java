package recall;
import java.util.Scanner;
public class MinMaxArray {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.println("Enter the number of elements in the array ");
		n= scanner.nextInt();
		int arr[]=new int[n];
		System.out.print("Enter " + n + " elements" );
		for(int i=0;i<n;i++) {
			arr[i]=scanner.nextInt();
		}
		int max = arr[0];
		int min = arr[0];
		for(int i =0 ;i<n ;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
			if(arr[i]<min) {
				min = arr[i];
			}
		}
		System.out.println("The maximum element in this array is " + max);
		System.out.println("The minimum element in this array is "+ min);
		scanner.close();
		}

}
