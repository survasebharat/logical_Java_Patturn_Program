package basic_logical_program;

import java.util.Scanner;

public class countEvenOddNumber {

	public static void main(String[] args) {
		
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter a Number");
		int num  = sc.nextInt();
		
		int even_no = 0;
		int odd_no = 0;
		
		while(num>0)
		{
			int rem = num%10;
			
			if(rem%2==0)
			{
				even_no++;
			}
			else {
				odd_no++;
			}
			num = num/10;
		}
		
		System.out.println("even No ="+even_no);
		System.out.println("OddNumber ="+odd_no);
		
	}
}
