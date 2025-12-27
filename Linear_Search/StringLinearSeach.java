package Linear_Search;

import java.util.Arrays;
import java.util.Scanner;

public class StringLinearSeach 
{
  public static void main(String[] args)
  {
	  Scanner scan =new Scanner(System.in);
	  System.out.println("Enter the string:");
	String name=scan.nextLine();
	System.out.println("Enter the the character:");
	char ch=scan.next().charAt(0);
	System.out.println(linearSearch_1(name,ch));
	System.out.println(linearSearch_2(name,ch));
	System.out.println(linearSearch_3(name,ch));
	
	System.out.println(Arrays.toString(name.toCharArray())); 
	
 }
  
  //function it return the boolean
  
  static boolean linearSearch_1(String str,char ch)
  {
	  if(str.length()-1==0)
	  {
		  return false;
	  }
	  else
	  {
		  for(int i=0;i<=str.length()-1;i++)
		  {
			if(ch==str.charAt(i))
			{
				return true;
			}
		  }
	  }
	  return false;
  }
  
  //function it return the character
  
  static char linearSearch_2(String str,char ch)
  {
	  if(str.length()-1==0)
	  {
		  return '1';
	  }
	  else
	  {
		  for(int i=0;i<=str.length()-1;i++)
		  {
			if(ch==str.charAt(i))
			{
				return ch;
			}
		  }
	  }
	  return '1';
  }
  
//function it return the character
  
  static char linearSearch_3(String str,char ch)
  {
	  if(str.length()-1==0)
	  {
		  return Character.MAX_LOW_SURROGATE;
	  }
	  else
	  {
		  for(char ch1:str.toCharArray())
		  {
			if(ch==ch1)
			{
				return ch;
			}
		  }
	  }
	  return Character.MAX_LOW_SURROGATE;
  }
}
