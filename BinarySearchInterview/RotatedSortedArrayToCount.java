package BinarySearchInterview;

public class RotatedSortedArrayToCount 
{
 
	public static void main(String[] args) {
	int []arr= {4,5,6,7,8,9,1,2,3};
	System.out.println(countRotation(arr));
	
	}
	
	static int countRotation(int[]nums)
	{
	    int pivot=findPivot(nums);
	    if(pivot==-1)
	    {
	    	return 0;
	    }
	   return pivot+1;
	}
	
	  // Find pivot: index where rotation happens
    static int findPivot(int[] nums) {
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: pivot found
            if (mid < end && nums[mid] > nums[mid + 1]) {
                return mid;
            }

            // Case 2: pivot is before mid
            if (mid > start && nums[mid] < nums[mid - 1]) {
                return mid - 1;
            }

            // Decide which side to go
            if (nums[start] <= nums[mid]) {
                // Left side is sorted, so pivot must be on right
                start = mid + 1;
            } else {
                end= mid - 1;
            }
        }

        return-1; // No rotation
    }
	 
    //find the pivot element depulate array.
	  static int findPivotDepulate(int[] nums) {
	        int start = 0, end = nums.length - 1;

	        while (start <= end) {
	            int mid = start + (end - start) / 2;

	            // Case 1: pivot found
	            if (mid < end && nums[mid] > nums[mid + 1]) {
	                return mid;
	            }

	            // Case 2: pivot is before mid
	            if (mid > start && nums[mid] < nums[mid - 1]) {
	                return mid - 1;
	            }

	            // Decide which side to go
	           if(nums[mid]==nums[start] &&nums[mid]==nums[end])
	           {
	        	   if(nums[start]>nums[start+1])
	        	   {
	        		   return start;
	        	   }
	        	   start++;
	        	   if(nums[end]<nums[end-1])
	        	   {
	        		   return end-1;
	        	   }
	        	   end++;
	           }
	           //left side chek to complicated
	           else if((nums[start]<nums[mid]) || (nums[start]==nums[mid]) &&(nums[mid]>nums[end]))
	           {
	        	   start=mid+1;
	           }
	           else {
	        	   end=mid-1;
	           }
            }
			return 0;
	        
	}
	
}
