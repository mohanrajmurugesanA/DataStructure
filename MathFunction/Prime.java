package MathFunction;

public class Prime {

	public static void main(String[] args) {
		
		for(int i=1;i<=50;i++) {
		System.out.println(i+" "+isPrime(i)+" \n");
		}
	}
	static boolean isPrime(int n) {
		if(n<=1)return false;
		int i=2;
		while(i*i<=n) {
			if(n%i==0) {
				return false;	
			}
			i++;
		}
		return true;
	}
}
