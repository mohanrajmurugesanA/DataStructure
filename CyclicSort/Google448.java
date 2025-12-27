package CyclicSort;

import java.util.ArrayList;
import java.util.List;

public class Google448 {

	public static void main(String[] args) {
		int []arr= {4,3,2,7,8,2,3,1};
		System.out.println(cyclicSort(arr));
		
	}
	static List<Integer> cyclicSort(int []nums){
		
			int i=0;
			 while(i<nums.length){
				int correctIndex=nums[i]-1;
				if( nums[i]!=nums[correctIndex] && nums[i]<nums.length) {
					swap(nums,i,correctIndex);
				}else {
					i++;
				}
			}
			 //for the index..
			 
			 List<Integer> list=new ArrayList<>();
			 for(int j=0;j<nums.length;j++) {
				 if(nums[j]!=j+1) {
					 list.add(j+1);
				 }
			 }
			 return list;
			
		}
		
		static void  swap(int[]arr,int first,int second) {
			int temp=arr[first];
			arr[first]=arr[second];
			arr[second]=temp;
		}
}
