package Linear_Search;

public class LeedCode1672 
{
  public static void main(String[] args) 
  {
	int[][]account= {{1,2,3},{3,4,5},{3,4}};
	int result=maximumWealth(account);
	System.out.println(result);
 }
  
  static int maximumWealth(int[][] accounts) {
	
	int maxsum=Integer.MIN_VALUE; 
	  for(int i=0;i<accounts.length;i++)
	  {
		  int sum =0;
		  for(int j=0;j<accounts[i].length;j++)
		  { 
			  sum+=accounts[i][j];  
		  }
		  if(sum>maxsum)
		  {
			  maxsum=sum;
		  } 
	  }
	  return maxsum;
  }
  
//  it is for each loop.
  
//  for(int []i:accounts)
//  {
//	  int sum =0;
//	  for(int j:i)
//	  { 
//		  sum+=j;  
//	  }
//	  if(sum>maxsum)
//	  {
//		  maxsum=sum;
//	  } 
//  }
//  return maxsum;
  
}
