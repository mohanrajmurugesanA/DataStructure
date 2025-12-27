package Mohan;

public class SecondMinValue {

	public static void main(String[] args) {
		
		int []arr= {1,2,3,4,1,2,7,89,6};
		System.out.println(secondMin(arr));
	}
	static int secondMin(int []arr) {
		int min1=0;
		int min2=0;
		if(arr[0]<arr[1]) {
			min1=arr[0];
			min2=arr[1];
		}
		else {
			min1=arr[1];
			min2=arr[0];
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min1) {
				min2=min1;
				min1=arr[i];
			}else if(arr[i]<min2 && min1!=arr[i]) {
				min2=arr[i];
			}
		}
		
		return min2;
	}
}
