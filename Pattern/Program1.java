package Pattern;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
		 Scanner scan=new Scanner(System.in);
		 System.out.print("Enter the number:");
		 int n=scan.nextInt();
//		 pattern1(n);
//		 pattern2(n);
//		 pattern3(n);
//		 pattern4(n);
//		 pattern5(n);
//		 pattern6(n);
//		 pattern7(n);
//		 pattern8(n);
		 pattern9(n);
		 
	}
	static void pattern1(int n) {
		System.out.println("pattern 1");
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	
	static void pattern2(int n) {
		System.out.println("pattern 2");
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	static void pattern3(int n) {
		System.out.println("pattern 3");
		for(int i=0;i<n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	static void pattern4(int n) {
		System.out.println("pattern 4");
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	
	static void pattern5(int n) {
		System.out.println("pattern 5");
		for(int i=1;i<=n*2-1;i++) {
			int print=(i>n) ? n*2-i:i;
			for(int j=1;j<=print;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	static void pattern6(int n) {
		System.out.println("pattern 6");
		for(int i=0;i<2*n-1;i++) {
		    
		    int total = (i < n) ? i+1:  2*n - i - 1;
		    int space = n - total;
		    
		    for(int k=0;k<space;k++) {
		        System.out.print(" ");
		    }
		    for(int j=0;j<total;j++) {
		        System.out.print("* ");
		    }
		    System.out.println();
		}
	}
	
	static void pattern7(int n) {
		System.out.println("pattern 7");
		for(int row=1;row<=n;row++) {
			for(int space=1;space<= n-row;space++) {
				System.out.print("  ");
			}
			for(int col=row;col>=1;col--) {
				System.out.print(col+" ");
			}
			for(int col=2;col<=row;col++) {
				System.out.print(col+" ");
			}
			System.out.println();
		}
	}
	
	
	static void pattern8(int n) {
	    System.out.println("pattern 8");
	    for(int row=1; row<=2*n-1; row++) {
	        int total = (row <= n) ? row : 2*n - row;
	        
	        for(int space=0; space<n-total; space++) {
	            System.out.print("  ");
	        }
	        for(int col=total; col>=1; col--) {
	            System.out.print(col+" ");
	        }
	        for(int col=2; col<=total; col++) {
	            System.out.print(col+" ");
	        }
	        System.out.println();
	    }
	}

	
	static void pattern9(int n) {
	    System.out.println("pattern 9");
	    int num=n;
	   n=2*n;
	    for(int i=0;i<=n;i++) {
	    	for(int j=0;j<=n;j++) {
	    		int print =num-Math.min(Math.min(i, j), Math.min(n-i, n-j));
	    		System.out.print(print+" ");
	    	}
	    	System.out.println();
	    }
	
	}
}

