package recall;
import java.util.Scanner;
public class FibonacciDemo {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		int n ;
		System.out.println("Enter the number of terms  ");
		n = scanner.nextInt();
		int first = 0;
		int second = 1;
		System.out.print("Fibonacci Series " + first + "," + second + ",");
		for(int i=2;i<=n;i++) {
			int next;
			next = first + second;
			System.out.print(next + ",");
			first = second;
			second = next;
			scanner.close();
		}
	}

}
