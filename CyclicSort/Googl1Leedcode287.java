
//Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
//There is only one repeated number in nums, return this repeated number.
//You must solve the problem without modifying the array nums and using only constant extra space.
//Example 1:
//Input: nums = [1,3,4,2,2]
//Output: 2



package CyclicSort;
public class Googl1Leedcode287 {

	
	public static void main(String[] args) {
		int arr[]= {1,3,4,2,2};
		System.out.println(findDuplicate(arr));
	}
	static int findDuplicate(int[] nums) {
       
		int i=0;
		while(i<nums.length) {
			if(nums[i]!=i+1) {
				int  index=nums[i]-1;
				if(nums[i]!=nums[index]) {
					swap(nums,i,index);
				}else {
					return nums[i];
				}
			}else {
				i++;
			}
		}
		return -1;
    }
	static void swap(int []arr,int start, int end) {
		int temp=arr[start];
		arr[start]=arr[end];
		arr[end]=temp;
	}
}
