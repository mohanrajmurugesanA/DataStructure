 package Linear_Search;

public class LeedCode1295
{
   
	public static void main(String[] args) 
	{
	  int [] arr= {1,22,343,43,3,3456,90,8,-1,-1233};
	  System.out.println(findNumber( arr));
	  
	}
	
	//main function 
	
	static int findNumber(int[] arr)
	{
		int count =0;
		for(int num:arr)
		{
		   if(even(num))
		  {
			count++;
		  }
		  
	    }
		return count;
	}
	
	
	//it function whether a number contain even digit or not
	
	static boolean even(int num)
	{
		int numberofdigit=digit2(num);
		if(numberofdigit%2==0)
		{
		
			if(numberofdigit!=0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		return false;
	}
	
	
	//it function count the number
	static int digit(int num)
	{
		if(num==0)
		{
			return 1;
		}
		
		if(num<0)
		{
			return num*-1;
		}
		int count=0;
		while(num>0)
		{
			count++;
			num=num/10;
		}
		
		return count;
	}
	static int digit2(int num)
	{
		if(num==0)
		{
			return 1;
		}
		
		if(num<0)
		{
			return num*-1;
		}
		return (int) (Math.log10(num)+1);
	}
}
