package Linear_Search;

import java.util.Arrays;

public class Arrrat2D {

	public static void main(String[] args)
	{
	 int []	[] arr= {
			 {1,2,3,4,-6},
			 {-8,-9,-89,78,340,3},
			 {12,34,56},
			 {1,2,4,5}
	 };
	 
      int target=34;
      int [] ans=array2D(arr,target);
      int  ans1=array2D_Max(arr);
      int  ans2=array2D_Min(arr);
      System.out.println("The search index:"+Arrays.toString(ans)+"\n");
      System.out.println("The max value:"+ans1+"\n");
      System.out.println("The mix value:"+ans2);
	}
	
	//function for 2D Array in search concept.
	
    static int[] array2D(int [][]arr,int target)
    {
    	
    		for(int i=0;i<arr.length;i++)
    		{
    			for(int j=0;j<arr[i].length;j++)
    			{
    				if(arr[i][j]==target)
    				{
    					return  new int []{i,j};
    				}
    			}
    		}
			return new int[] {-1,-1};
    }
    
    
    //function for max in 2D Array.
    
    static int array2D_Max(int [][]arr)
    {
    	int max=arr[0][0];
    		for(int i=0;i<arr.length;i++)
    		{
    			for(int j=0;j<arr[i].length;j++)
    			{
    				if(arr[i][j]>max)
    				{
    					max=arr[i][j];
    				}
    				
    			}
    		}
    		return  max;
    }
    
    
//function for min in 2D Array.
    
    static int array2D_Min(int [][]arr)
    {
    	int min=arr[0][0];
    		for(int i=0;i<arr.length;i++)
    		{
    			for(int j=0;j<arr[i].length;j++)
    			{
    				if(arr[i][j]<min)
    				{
    					min=arr[i][j];
    				}
    				
    			}
    		}
    		return  min;
    }
    
}
