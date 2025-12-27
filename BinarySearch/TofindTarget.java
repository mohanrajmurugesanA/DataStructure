package BinarySearch;

public class TofindTarget 
{
   
	public static void main(String[] args) 
	{
		int [] array= {-144,-90,-33, -11, -5, -1, 2,80, 5, 7, 10, 22, 34, 80, 910};
//		int [] array= {99,88,77,66,55,44,33,22,11,10};
		int target=-5;
		System.out.println(" The index value:"+index(array,target));
		
	}
	
	
	//this function return the index and work only the asscdending
	
	static int index(int []arr,int target)
	{
		int start=0;
		int end=arr.length-1;
		
		while(start<=end)
		{
			int mid=start+(end-start)/2;
			
			if(target<arr[mid])
			{
				end=mid-1;
				
			}
			else if(target>arr[mid])
			{
			start=mid+1;
			
			}
			else
			{
				return  arr[mid];
			}
		}
		return Integer.MIN_VALUE;
		
	}
}
