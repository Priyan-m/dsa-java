package recall;
import java.util.Scanner;
public class ReverseArray {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the number of elements in an array ");
		int n=scanner.nextInt();
		int arr[] =new int[n];
		System.out.print("Enter "+ n + "  elements " );
		for(int i =0;i<n;i++) {
			arr[i]=scanner.nextInt();
		}
		int left =0;
		int right = n-1;
		while(left<right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right]= temp;
			left++;
			right--;
		}
		System.out.println("Reversed Array");
		for(int num :arr) {
			System.out.print(num + " ");
		}
		scanner.close();
	}

}
