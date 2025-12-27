package Srting;

public class StringPerformance {

	 public static void main(String[] args) {
		String serice="";
		char ch=' ';
		for(int i=0;i<26;i++) {
			 ch=(char)('A'+i);
			 serice+=ch;
			 System.out.println(ch);	
		}
		System.out.println(serice);	
		
	}
}
