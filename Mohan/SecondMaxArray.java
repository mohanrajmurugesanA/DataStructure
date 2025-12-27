package Mohan;

public class SecondMaxArray {
 public static void main(String[] args) {
int []arr= {9,8,7,6,5,4};	
System.out.println(max(arr));
}
 static int max(int []arr) {
	 int len=arr.length;
	 int max1=0;int max2=0;
	 if(arr[0]>arr[1]) {
		 max1=arr[0];
		 max2=arr[1];
	 }else {
		 max1=arr[1];
		 max2=arr[0];
	 }
	 for(int i=0;i<len;i++) {
		 if(arr[i]>max1) {
			 max2=max1;
			 max1=arr[i];
		 }
		 else if(arr[i]>max2 && arr[i] != max1) {
			 max2=arr[i];
		 }
	 }
	 return max2;
 }
}
