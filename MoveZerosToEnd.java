package recall;
public class MoveZerosToEnd {
	public static void main(String args[]) {
	int nums[]= {0,0,4,3,0,12,1,9,0};
	int NonZeroIndex = 0;
	for(int num : nums) {
		if(num!=0) {
			nums[NonZeroIndex++]=num;
		}
		
	}
	while(NonZeroIndex<nums.length) {
		nums[NonZeroIndex++]=0;
	}
	for(int num:nums) {
		System.out.print(num +" ");
	}
}
}
