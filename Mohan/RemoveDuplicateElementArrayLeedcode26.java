
//Input: nums = [0,0,1,1,1,2,2,3,3,4]

package Mohan;

import java.util.Arrays;

public class RemoveDuplicateElementArrayLeedcode26 {

	public static void main(String[] args) {
		
		int []arr= {0,0,1,1,1,2,2,3,3,4};
		System.out.println(Arrays.toString(removeDuplicates(arr)));
	}
	static int[] removeDuplicates(int[] nums) {
     
	if(nums.length==0)return new int [] {};
	
	int k=1;
	for(int i=0;i<nums.length;i++)
	{
		if(nums[i]!=nums[k-1]) {
			nums[k]=nums[i];
			k++;
		}
	}
	return new int [] {k};
		
    }
}
