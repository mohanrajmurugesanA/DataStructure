//Input: letters = ["c","f","j"], target = "a"

package BinarySearchInterview;
public class FindSmallestLetterFromGreaterThanTaaarget {

	public static void main(String[] args) {
		char arr[]= {'c','f','j','z'};
		char target='j';
		System.out.println(nextGreatestLetter(arr,target));
		
	}
	static char nextGreatestLetter(char[] letters, char target) 
	{
		int s=0;
		int e=letters.length-1;
		while(s<=e)
		{
			int m=s+(e-s)/2;
			if(target<letters[m])
			{
				e=m-1;
			}
			else
			{
				s=m+1;
			}
		}
		
		return letters[s%letters.length];
	}
}
