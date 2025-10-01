package recall;
import java.util.Scanner;
public class ASCIIValue {
	public  static void main (String args[]) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("ENTER  A CHARACTER ");
		char ch = scanner.next().charAt(0);
		int ascii = (int) ch; // convert character into ascii
		System.out.println("The ASCII value of " + ch + " is  " + ascii);
		scanner.close();
	}
}
