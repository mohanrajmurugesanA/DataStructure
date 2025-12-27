package BinarySearchInterview;

public class CeilingOfaNumber
{
  
	public static void main(String[] args) {
		int []arr= {2,3,5,9,14,16,18};
		int target=10;
		System.out.println(searchArray(arr,target));
		
		
	}
	static int searchArray(int []arr,int target)
	{
		//grater or equal to the array.
		if(target>arr[arr.length-1])
		{
			return -1;
		}
		
		int s=0;
		int e=arr.length-1;
		boolean isAsc=arr[s]<arr[e];
		while(s<=e)
		{
			int m=s+(e-s)/2;
			if(target==arr[m])
			{
			  return arr[m];	
			}
			else
			{
				if(isAsc)
				{
					if(target<arr[m])
					{
						e=m-1;
					}
					else
					{
						s=m+1;
					}
				}
				else
				{
					if(target>arr[m])
					{
						e=m-1;
					}
					else
					{
					   s=m+1;	
					}
				}
			}
			
		}
		
		return arr[s];
     }
}
