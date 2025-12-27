package BitwieNumberSystem;

public class BitwiseOperator {

	public static void main(String[] args) {
		int num=381;
		System.out.println(addDigits(num));
	}
	static int addDigits(int num) {
  
		while(num>=10) {
			int sum=0;
			while(num>0) {
			sum+=num%10;
			num/=10;
		}
			num=sum;
	}
		return num;   
		
		
		
		
		//or method  
		
		
//		if (num == 0) return 0;
//        return 1 + (num - 1) % 9;
    }
}
