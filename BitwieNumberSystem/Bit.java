package BitwieNumberSystem;

public class Bit {

	public static void main(String[] args) {
		int []a= {1,2,3,4,5};int n=5-1  ;
		for(int i=0;i<a.length;i++) {
			if(i==n) {
				System.out.println(n&(1<<(n-1)));
			}
		}
	}
}
