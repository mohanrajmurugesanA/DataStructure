package BinarySearchInterview;

public class RotatedSortedArrayInDeuplacte 
{
 public static void main(String[] args) {
	 int []arr= {2,9,2,2,2};
	 int target=9;
	 System.out.println(search(arr,target));
}
 static int search(int[] nums, int target)
 {
	 
		        int pivot = findPivot(nums);

		        // If no pivot, the array is not rotated
		        if (pivot == -1) {
		            return binarySearch(nums, target, 0, nums.length - 1);
		        }

		        // If pivot is the target
		        if (nums[pivot] == target) {
		            return pivot;
		        }

		        // If target is in the left sorted portion
		        if (target >= nums[0]) {
		            return binarySearch(nums, target, 0, pivot - 1);
		        }

		        // Else, it's in the right sorted portion
		        return binarySearch(nums, target, pivot + 1, nums.length - 1);
		    }

		    // Standard binary search
		    static int binarySearch(int[] arr, int target, int start, int end) {
		        while (start <= end) {
		            int mid = start + (end - start) / 2;

		            if (target < arr[mid]) {
		                end = mid - 1;
		            } else if (target > arr[mid]) {
		                start = mid + 1;
		            } else {
		                return mid;
		            }
		        }
		        return -1;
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
		        return -1; // No rotation
		    }
		}

