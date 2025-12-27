package Linear_Search;

import java.util.Scanner;

public class LinearSearch_1 {

	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("entre size:");
		int size=scan.nextInt();
		int [] arr=new int[size];//size
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("enter the value of array:");
			arr[i]=scan.nextInt();//element
		}
		
		System.out.println("enter the target  element:");
		int target =scan.nextInt(); //target
		
		int result=linearSearch(arr,target);
		System.out.println("It is index of the array:"+result);
		System.out.println("It is element of array:"+linearSearch_1(arr,target));
		System.out.println("It is element of array:"+linearSearch_2(arr,target));
		

	}
	
	//function it return index
	
      static int linearSearch(int []arr,int target)
      {
    	  if(arr.length==0)
    	  {
    		  return -1;
    	  }
    	  
    	  else
    	  {
    		  for(int i=0;i<=arr.length-1;i++)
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
      
      //function it return for element
      
      static int linearSearch_1(int []arr,int target)
      {
    	  if(arr.length==0)
    	  {
    		  return -1;
    	  }
    	  
    	  else
    	  {
    		  for(int i:arr)
    		  {
    			  int element =i;
    			  if(element == target)
    			  {
    				  return element;
    			  }
    		  }
    	  }
    	  
    	  
    	  
    	  return -1;//function return type
      }
      
      
 //function it return  boolean
      
      static boolean linearSearch_2(int []arr,int target)
      {
    	  if(arr.length==0)
    	  {
    		  return false;
    	  }
    	  
    	  else
    	  {
    		  for(int i:arr)
    		  {
    			  int element =i;
    			  if(element == target)
    			  {
    				  return true;
    			  }
    		  }
    	  }
    	  
    	  
    	  
    	  return false;//function return type
      }
}
