package basic_logical_program;

public class MinMaxNoOFDigites {

	public static void main(String[] args) {
		
		int n =298;
		maxmin( n);
	}
	static private void maxmin(int n)
	{
		int d ;
		int min  = Integer.MIN_VALUE;
		int max = Integer.MAX_VALUE;
		
		while(n!=0)
		{
			d=n%10;
			min = Math.min(min, d);
			max = Math.max(max, d);
			
			n=n/10;
		}
		System.out.println("min digit in the number ="+min);
		System.out.println("max digit in the Number = "+max);
	}
}
