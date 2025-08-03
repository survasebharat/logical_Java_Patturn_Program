package basic_logical_program;

import java.util.Scanner;

public class NumberisPrime {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int num =sc.nextInt();
		int count =0;
		
		if(num>1)
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
				{
					count++;
				}
				
					
			}
			if(count==2)
			{
				System.out.println("Number is  a Prime Number"+num);
			}
			else
			{
				System.out.println("Number is  Not Prime Numebr"+num);
			}
		}
		else
		{
			System.out.println("Number is Not  a Prime Number"+num);
		}
	}
}
