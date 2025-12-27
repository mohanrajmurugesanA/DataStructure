package Linear_Search;

public class LinearSearchMinmumber
{
    
	public static void main(String[] args) 
	{
		int [] arr= {5,-8,345,5,3123,-90,-89,89,-3,4,10,78,-19,89,-1};
		System.out.println(linearSearch_Min(arr));
		System.out.println(linearSearch_Max(arr));
	}
	
	//function for linearsearch_min
	
	   static int  linearSearch_Min(int []arr)
	      {
	    	  if(arr.length==0)
	    	  {
	    		  return Integer.MIN_VALUE;
	    	  }
	    	  
	    	  else
	    	  {
	    		  int min=arr[0];
	    		 
	    		  for(int i=0;i<=arr.length-1;i++)
	    		  {
	    			   
	    			  if(arr[i]<min )
	    			  {
	    				 min=arr[i];  
	    			  }
	    		  }
	    		 
	    		  return min;

	    	  }
	    	 
	    	 
	     }
	    	  
	    	  
	    	  
	    	 
	//function for linearSearch _max      
	   
	   static int linearSearch_Max(int []arr)
	      {
	    	  if(arr.length==0)
	    	  {
	    		  return -1;
	    	  }
	    	  
	    	  else
	    	  {
	    		  int max=arr[0];
	    		  for(int i=0;i<=arr.length-1;i++)
	    		  {
	    			  int element =arr[i];
	    			  if(element>max )
	    			  {
	    				  max=arr[i];  
	    			  }
	    			 
	    		  }
	    		  return max;
	    	  }
	    	  
	    	  
	    	  
	    	  
	      }
}
