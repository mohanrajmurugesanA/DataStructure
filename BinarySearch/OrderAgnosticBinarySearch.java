package BinarySearch;

public class OrderAgnosticBinarySearch 
{
  public static void main(String[] args) 
  {
//	  int [] array= {-144,-90,-33, -11, -5, -1, 2, 5, 7, 10, 22, 34, 80, 910};
	  int [] array= {99,88,77,66,55,44,33,22,11,10};
		int target=11;
		System.out.println(" The index value:"+search(array,target));
	  
 }
  // this function work both asc and des
  
  static int search(int[] arr,int target)
  {
	  int s=0;
	  int end=arr.length-1;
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
	  
	  return Integer.MIN_VALUE;
  }
}
