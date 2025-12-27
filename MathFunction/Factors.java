package MathFunction;

import java.util.ArrayList;
import java.util.List;

public class Factors {

	public static void main(String[] args) {
		factorNumber3(20);
	}
	//O(n)
	static void factorNumber1(int n) {
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.print(i+" ");
			}
		}
	}
	
	
	//O(squr(n))
	static void factorNumber2(int n) {
		for(int i=1;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				if(n/i==i) {
					System.out.print(i+" ");
				}else {
				System.out.print(i+" "+n/i+" ");
				}
			}
		}
	}
	
	//same the time and space complicity
	
	static void factorNumber3(int n) {
		
		List<Integer>list=new ArrayList<>();
		
		for(int i=1;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				if(n/i==i) {
					System.out.print(i+" ");
				}else {
					System.out.print(i+" ");
				list.add(n/i);
				}
			}
		}
		for(int j=list.size()-1;j>=0;j--) {
			System.out.print(list.get(j)+" ");
		}
	}
}
