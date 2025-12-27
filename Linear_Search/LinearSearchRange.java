package Linear_Search;

public class LinearSearchRange
{
   public static void main(String[] args) 
   {
	   int [] arr= {1,2,3,4,5,-1,3,-4,-8,9,29,90,-32,-78};
	   int target=-1;
	   int start=3,end=9;
	   System.out.println(linearSearch(arr,target,start,end));
	
  }
   //function it return index
			
		      static int linearSearch(int []arr,int target,int start,int end)
		      {
		    	  if(arr.length==0)
		    	  {
		    		  return -1;
		    	  }
		    	  
		    	  else
		    	  {
		    		  for(int i=start;i<=end;i++)
		    		  {
		    			  int element =arr[i];
		    			  if(element == target)
		    			  {
		    				  return i;
		    			  }
		    		  }
		    	  }
		    	  
		    	  
		    	  
		    	  return -1;//function return type
		      }
		      
}
