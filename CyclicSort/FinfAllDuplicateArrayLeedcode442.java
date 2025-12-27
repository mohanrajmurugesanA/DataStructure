//Input: nums = [4,3,2,7,8,2,3,1]
//Output: [2,3]


package CyclicSort;

import java.util.ArrayList;
import java.util.List;

public class FinfAllDuplicateArrayLeedcode442 {

	public static void main(String[] args) {
		
		int []nums= {4,3,2,7,8,2,3,1};
		System.out.println(findDuplicates(nums));
	}
	static List<Integer> findDuplicates(int[] nums) {
         
		int i=0;
		while(i<nums.length) {
				int corectindex=nums[i]-1;
				if(nums[i]!=nums[corectindex] ) {
					swap(nums,i,corectindex);
				}else {
					i++;

			}
		}
		
		List <Integer>list=new ArrayList<>();
		
		for(int j=0;j<nums.length;j++) {
			if(nums[j]!=j+1) {
				list.add(nums[j]);
			}
		}
		return list;
    }
	static void swap (int [] arr,int i,int e) {
		int temp=arr[i];
		arr[i]=arr[e];
		arr[e]=temp;
	}
}
