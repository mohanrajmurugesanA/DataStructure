package InsertionSort;

import java.util.Arrays;

public class Program1 {

	public static void main(String[] args) {
		int []arr= {3,5,4,1,2};
		System.out.println(Arrays.toString(insertion(arr)));
	}
	static int [] insertion(int []arr) {
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=i+1;j>0;j--) {
				if(arr[j]<arr[j-1]) {
					int temp=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=temp;
				}
			}
		}
		
		return arr;
	}
}
