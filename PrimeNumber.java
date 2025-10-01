package recall;
import java.util.Scanner;
public class PrimeNumber {  // 0 root n complexicity
	public static void main (String args[]) {
		Scanner scanner = new Scanner(System.in);
		int n;
		System.out.println("To check whether a number is prime or not");
		n = scanner.nextInt();
		boolean isPrime = true;
		if(n<=1) {
			 isPrime = false;
		}else if(n==2){
			 isPrime = true;
		}
		else if(n%2==0){
			 isPrime = false;
		}
		else {
			for(int i = 3; i<=Math.sqrt(n); i+=2) {  // check only odd numbers to root n
				//Why Do We Start From i = 3 Instead of i = 2?
//				We already check if n is even before the loop (n % 2 == 0).
//				If n is even, it's not prime (except for 2).
//				So, we start checking only odd numbers from 3 onward.
//				Why Do We Check Up to √n?
//				If n has a factor greater than √n, then it must have a smaller factor before √n.
//				Example:
//				Let’s check if 37 is prime.
//				The square root of 37 is 6.08.
//				If 37 is divisible by any number less than or equal to 6, then it's not prime.
//				If no divisor is found within this range, then 37 is prime.
//				✅ This reduces the number of checks significantly from O(n) to O(√n).
//
//				Why Do We Increment i by 2 (i += 2)?
//				We skip even numbers because we already handled 2 separately.
//				Only odd numbers can be prime (except 2).
//				Checking even numbers is unnecessary and slows down the program.
//				✅ This reduces the number of iterations by half!
//
//				Example Walkthrough (Checking If n = 37 Is Prime)
//				Step 1: Check Smallest Cases
//				37 > 1 → ✅ Proceed.
//				37 is not even, so skip the check for 2.
				if(n%i==0) {
					 isPrime = false;
					break;
				}
			}
		}
		if(isPrime==true) {
			System.out.println("The given number is a prime number ");
		}
		else{
			System.out.println("The given number is not a prime number ");
			scanner.close();
		}
	}
}
