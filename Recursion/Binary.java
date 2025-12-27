package Recursion;

public class Binary {

	public static void main(String[] args) {
		
		int []arr= {11,22,45,66,68,93,98};
		System.out.println(search(arr,98,0,arr.length-1));
		
	}
	static int search(int []arr,int traget,int start,int end) {
		if(start>end) {
			return -1;
		}
		int mid=start+(end-start)/2;
		if(traget==arr[mid]) {
			return mid;
		}
			if(traget>arr[mid]) {
				return search(arr,traget,mid+1,end);
			}
			
			return search(arr,traget,start,mid-1);
	}
}
