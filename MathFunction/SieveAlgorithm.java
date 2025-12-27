package MathFunction;

public class SieveAlgorithm {

	public static void main(String[] args) {
		
		int n=100000;
		boolean[]arr=new boolean[n+1];
		isPrime(n,arr);
		
	}
	
	//all the element is false...
	static void isPrime(int n,boolean[]arr) {
		for(int i=2;i*i<=n;i++) {
			if(!arr[i]) {
				for(int j=i*2;j<=n;j+=i) {
					arr[j]=true;
				}
			}
		}
		//printing
		for(int i=2;i<=n;i++) {
			if(!arr[i]) {
				System.out.print(i+" ");
			}
		}
		
	}
}
//note:
//	*)the true it mean is not a prime 
//    *)the false it mean is prime