package Recursion;

public class SumOfDigit {

	public static void main(String[] args) {
		
		int n=1456;
		System.out.println(sumOf(n));
	}
	static int sumOf(int n) {
		if(n==0)return 0;
		return (n%10) +sumOf(n/10);
	}
}
