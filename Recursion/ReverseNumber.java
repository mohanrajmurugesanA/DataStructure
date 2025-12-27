package Recursion;

public class ReverseNumber {
	
 public static void main(String[] args) {
	
	 int n=5;
	 reverse2(n);
   }
 static void reverse(int n) {
	 if(n==0){
			System.out.println(n);
			return;
		}
	System.out.println(n);
	reverse(n-1);
	
 }
 static void reverse1(int n) {
	 if(n==0) {
		 return;
	 }
	 reverse1(n-1);
	 System.out.println(n);
  }
 
 
 static void reverse2(int n) {
	 if(n==0) {
		 return;
	 }
	 System.out.println(n);
	 reverse2(n-1);
	 System.out.println(n);
  }
}
