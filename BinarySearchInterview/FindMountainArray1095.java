


	//Input: mountainArr = [1,2,3,4,5,3,1], target = 3
	//Output: 2
	//Explanation: 3 exists in the array, at index=2 and index=5. Return the minimum index, which is 2




package BinarySearchInterview;

public class FindMountainArray1095 {

		public static void main(String[] args) {
			
			int [] arr= {1,2,3,4,5,3,1};int target=3;
			System.out.println(findInMountainArray(target,arr));
		}
		static int findInMountainArray(int target, int[] arr) {
	      
			int peak=peakIndex( arr);
			int start=0;
			int first=OrderAgnosticBinarySearch(arr, target, start,peak);
			if(first!=-1)
			{
				return first;
			}
			return OrderAgnosticBinarySearch(arr, target, start,peak);
			   
	    }
		static int peakIndex(int []arr)
		{
			int start =0;
			int end=arr.length-1;
			while(start<end)
			{
				int mid =start +(end-start)/2;
				if(arr[mid]>arr[mid+1])
				{
					end=mid;
				}
				else if(arr[mid]<arr[mid+1])
				{
					start=mid+1;
				}
			}
			return end;
			
		}
		static int OrderAgnosticBinarySearch(int []arr,int target,int s,int end)
		{
			
			  boolean isAsc=arr[s]<arr[end];
			  
			  while(s<=end)
			  {
				  int mid=s+(end-s)/2;
				  
				  
				  if(target==arr[mid])
				  {
					  return mid;
				  }
				  
				  if(isAsc)
				  {
					  if(target<arr[mid])
					  {
						  end=mid-1;
					  } 
					  else
					  {
						  s=mid+1;
					  }  
				  } else {
					  if(target>arr[mid])
					  {
						  end=mid-1;
					  }
					  else 
					  {
						  s=mid+1;
					  }
				  }  
			  }  
			  return -1;
		}
	}


