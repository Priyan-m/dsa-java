package recall;

import java.util.Arrays;

public class RotateArray {
	public static void rotate(int arr[],int start,int end) {
		while(start<end) {
		int temp = arr[start];
		arr[start]= arr[end];
		arr[end]= temp;
		start++;
		end--;
	}
	}
	public static void leftRotate(int arr[],int d) {
		int n =arr.length;
		if(n==0) {
			return;
	}
		d =d%n;
		rotate(arr,0,d-1);
		rotate(arr,d,n-1);
		rotate(arr,0,n-1);

}
	public static void main(String arg[]) {
		int arr[]= {1,2,3,4,5,6,7};
		int d=2;
		leftRotate(arr,d);
		System.out.println(Arrays.toString(arr));
		
	}
}
