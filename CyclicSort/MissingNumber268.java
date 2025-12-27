package CyclicSort;

import java.util.Arrays;

public class MissingNumber268 {

	public static void main(String[] args) {
		int []nums= {3,0,1,5,6,2,4};
		System.out.println(missingNumber(nums));
		
	}
   static int missingNumber(int[] nums) {
	   
	   int i=0;
	 while(i<nums.length) {
	 	   int index=nums[i];
	 	   if(nums[i] < nums.length && nums[i]!=nums[index]) {
	 		   swap(nums,i,index);
	 	   }else {
	 		   i++;
	 	   }
	 }
	 
	 // for the missing number...
	 for(int j=0;j<nums.length;j++) {
	 	   if(nums[j]!=j) {
	 		   return j;
	 	   }
	 	   
	 }
	 
	 //case 2 for the size of array which mean the array was all present
	 return nums.length;
	 }
	
   
   // same the swap..
   
	static void swap(int[]arr,int i,int index) {
	 int temp=arr[i];
	 arr[i]=arr[index];
	 arr[index]=temp;
	 
   }
}



//other method.....
//
//int len=nums.length;
//int mid=len*(len+1)/2;
//int sum=0;
//for(int i:nums) {
//	 sum+=i;
//}
//return mid-sum;


