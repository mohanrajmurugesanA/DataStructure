package Recursion;

import java.util.Scanner;

public class Fibonoco {

	public static void main(String[] args) {
		 Scanner scan=new Scanner(System.in);
		  System.out.println("Enter the number:");
		  int n=scan.nextInt();
//		for(int i=0;i<=n;i++) {
//			System.out.println(fibo(i));
//		}
		  System.out.println(formula(n));
		  
		  

	        double phi = (1 + Math.sqrt(5)) / 2;
	        double psi = (1 - Math.sqrt(5)) / 2;

	        double fibN = (Math.pow(phi, n) - Math.pow(psi, n)) / Math.sqrt(5);

	        System.out.println("Fibonacci(" + n + ") = " + Math.round(fibN));
	}
	
	
	static int formula(int n) {
	
		return (int)(Math.pow((1+Math.sqrt(5))/2, n)  / Math.sqrt(5));

	}
	
	
	static int fibo(int n) {
		if(n==0 ||n==1) {
			return n;
		}else {
			return fibo(n-1)+fibo(n-2);
		}
	}
	
}
