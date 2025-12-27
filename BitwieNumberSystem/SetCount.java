package BitwieNumberSystem;

public class SetCount {

	public static void main(String[] args) {
		
		int n=1000;
		System.out.println(Integer.toBinaryString(n));
		System.out.println(setCount(n));
	}
	static int setCount(int n) {
		int count =0;
		while(n>0) {
			count++;
			n=(n&(n-1));
		}
		
		return count;
	}
}
