

//hard leedcoed

//Example 1:
//
//Input: nums = [1,2,0]
//Output: 3
//Explanation: The numbers in the range [1,2] are all in the array.
//Example 2:
//
//Input: nums = [3,4,-1,1]
//Output: 2
//Explanation: 1 is in the array but 2 is missing.
//Example 3:
//
//Input: nums = [7,8,9,11,12]
//Output: 1
//Explanation: The smallest positive integer 1 is missing.
 

package CyclicSort;
public class FirstMissingNumberLeedcose41 {

	public static void main(String[] args) {
		int []nums= {7,8,9,11,12};
		System.out.println(firstMissingPositive(nums));
	}
	static int firstMissingPositive(int[] nums) {
        
		int i=0;
		while(i<nums.length) {
			int index=nums[i]-1;
			if(nums[i]>0 && nums[i]<nums.length && nums[i]!=nums[index]) {
				swap(nums,i,index);
			}else {
				i++;
			}
		}
		for(int j=0;j<nums.length;j++) {
			if(nums[j]!=j+1) {
				return j+1;
			}
		}
		return nums.length+1;
    }
	static void swap(int []arr,int s,int e) {
		int temp=arr[s];
		arr[s]=arr[e];
		arr[e]=temp;
	}
}
