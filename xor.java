package recall;
import java.util.Scanner;
public class xor {
	public static void main (String args[]) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the 1st number ");
		int a=scanner.nextInt();
		System.out.println("Enter the 2nd number ");
		int b = scanner.nextInt();
		// swapping using xor
		a = a^b;
		b = b^a;
		a = a^b;
		System.out.println("After swapping");
		System.out.println("1st number " + a);
		System.out.println("2nd number " +  b);
		scanner.close();
	}

}
