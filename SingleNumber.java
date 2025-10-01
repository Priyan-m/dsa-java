package recall;
public class SingleNumber {
	public static void main(String args[]) {
	int nums[]= {2,3,3,4,5,4,5,6,7,7,6};
	int unique = 0;
	for(int num:nums) {
		unique = unique^num;
	}
	System.out.println("The single is number is "+ unique);

}
}
