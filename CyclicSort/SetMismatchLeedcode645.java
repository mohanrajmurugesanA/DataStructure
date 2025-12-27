
//Input: nums = [1,2,2,4]
//Output: [2,3]  which is missing number,index

package CyclicSort;

import java.util.Arrays;

public class SetMismatchLeedcode645 {

	public static void main(String[] args) {
		int []nums= {1,2,2,4};
		System.out.println(Arrays.toString(findErrorNums(nums)));
	}
	static int[] findErrorNums(int[] nums) {
		int i=0;
		while(i<nums.length) {
			int index=nums[i]-1;
			if(nums[i]!=nums[index]) {
				swap(nums,i,index);
			}else {
				i++;
			}
		}
		
		for(int j=0;j<nums.length;j++) {
			if(nums[j]!=j+1) {
				return new int [] {nums[j],j+1};
			}
		}
        return new int[] {-1,-1}; 
    }
	static void swap(int[]arr,int s,int e) {
		int temp=arr[s];
		arr[s]=arr[e];
		arr[e]=temp;
	}
}
