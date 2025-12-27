package bubleSorting;

import java.util.Arrays;

public class Problem1 
{
 public static void main(String[] args) {
	int []arr= {1,2,3,-4,5,-6,7,-8};
	System.out.println(Arrays.toString(bubleSort(arr)));
}
 static int []bubleSort(int []arr){
	 boolean swap;
	 for(int i=0;i<arr.length;i++)
	 { 
		 swap=false;
		 for(int j=1;j<arr.length-i;j++)
		 {
			 if(arr[j]<arr[j-1]) {
			int  temp=arr[j];
			 arr[j]=arr[j-1];
			 arr[j-1]=temp;
			 swap=true;
		 }
		 }
		 if(!swap) break;
	 }
	 return arr;
 }
}
