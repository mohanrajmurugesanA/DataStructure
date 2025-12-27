package MathFunction;

public class SquareNewtonRaphsanMethod {

	public static void main(String[] args) {
		int n=40;
		System.out.printf("%.3f",NewtonRaphsanMethod(n));
	}
	static double NewtonRaphsanMethod(int n) {
		double x=n;
		double root;
		while(true) {
			root=0.5*(x+(n/x));
			if(Math.abs(root-x)<0.2) {
				break;
			}
			x=root;
		}
		return root;
	}
}
