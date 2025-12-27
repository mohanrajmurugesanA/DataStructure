package MathFunction;

public class BinarysearchSquare {

  public static void main(String[] args) {
	  int n=40;
	  int p=3;
	  System.out.printf("%.3f",square(n,p));
  }
  static double square(int n,int p) {
	double root=0.0;
	
	int s=0;
   int e=n;
   while(s<=n) {         //normal binary search before the decimal
	   int mid=s+(e-s)/2;
	   if(mid*mid==n) {
		   return root;
	   }
	   if(mid*mid>n) {
		   s=mid+1;
	   }else {
		   e=mid-1;
	   }
   }
   double inc=0.1;    //after the . decimal point
   for(int i=1;i<=p;i++) {
	   while(root*root<=n) {
		   root+=inc;
	   }
	   root-=inc;
	   inc/= 10;
   }

	  return root;
  }
}
