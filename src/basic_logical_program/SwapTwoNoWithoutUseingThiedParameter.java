package basic_logical_program;

public class SwapTwoNoWithoutUseingThiedParameter {

	public static void main(String[] args) {
		
		int x = 30;
		int y = 40;
		
		x = x+y; //70
		y = x - y;   //30
		x = x - y;   //40
		
		System.out.println("x is ="+x);
		System.out.println("y is ="+y);
		
	}
}
