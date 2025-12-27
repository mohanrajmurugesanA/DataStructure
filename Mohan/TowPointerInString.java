package Mohan;

import java.util.Arrays;

public class TowPointerInString {

	public static void main(String[] args) {
	  String []name={"MohanRaj","raja","suganth","manajo","hari","guna"};
	  reverse(name);
	  System.out.println(Arrays.toString(name));
	}
	static void reverse(String[] a)
	{
		int start=0;
		int end=a.length-1;
		while(start<end) {
			swap(a,start,end);
			start++;
			end--;
		}
			
	}
	static void swap(String []a,int s,int e) {
		String a1=a[s];
		a[s]=a[e];
		a[e]=a1;
	
	}
	
}
