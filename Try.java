package recall;

public class Try {
	public int add(int a1,int a2) {
		return a1+a2;
	}
	public static void main(String args[]) {
		int a1 = 5;
		int a2 = 7;
		Try T = new Try();
		int result = T.add(a1, a2);
		System.out.println("The result is "+ result);
	}

}
