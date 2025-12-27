

//Input: nums = [7,2,5,10,8], k = 2
//Output: 18
//Explanation: There are four ways to split nums into two subarrays.
//The best way is to split it into [7,2,5] and [10,8], where the largest sum among the two subarrays is only 18.

package BinarySearchInterview;
public class SplitArrayLargestSum 
{
  
	public static void main(String[] args) {
		int []arr= {7,2,5,10,8};
		int k=2;
		System.out.println(splitArray(arr,k));
	}
	static int splitArray(int[] nums, int k) {
       int start=0;
       int end=0;
       
       for(int i=0;i<nums.length;i++)
       {
    	   start=Math.max(start, nums[i]);  // max of array
    	   end+=nums[i]; //sum of array
       }
       
       while(start<end)
       {
    	   int mid=start+(end-start)/2;
       
       //calculate how piecse you can divied in this max sum. 
       int sum=0;
       int picese=1;
       for(int num :nums){
    	   if(sum+num >mid)
    	   {
    		   sum=num;
    		   picese++;
    	   }
    	   else {
    		   sum+=num;
    	   }  
       }if(picese>k)
	   {
		   start=mid+1;
	   }
	   else {
		   end=mid;
	   }
       
     }
		return start;   
    }
}
